package com.example.kenya29614_modulec2;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import com.example.kenya29614_modulec2.R;
import com.example.kenya29614_modulec2.adapters.CarouselAdapter;
import com.example.kenya29614_modulec2.adapters.HotelAdapter;
import com.example.kenya29614_modulec2.models.Hotel;

public class HomeFragment extends Fragment {
    private ViewPager2 carouselViewPager;
    private LinearLayout layoutDots;
    private RecyclerView rvHotels;
    private HotelAdapter hotelAdapter;
    private List<Hotel> hotelList;
    private Handler carouselHandler = new Handler();

    private Runnable carouselRunnable = new Runnable() {
        @Override
        public void run() {
            if (carouselViewPager != null && carouselViewPager.getAdapter() != null) {
                int currentItem = carouselViewPager.getCurrentItem();
                int totalItems = carouselViewPager.getAdapter().getItemCount();

                if (currentItem == totalItems - 1) {
                    carouselViewPager.setCurrentItem(0, true);
                } else {
                    carouselViewPager.setCurrentItem(currentItem + 1, true);
                }
            }
            carouselHandler.postDelayed(this, 3000);
        }
    };

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        initializeViews(view);
        setupCarousel();
        setupHotelList();

        return view;
    }

    private void initializeViews(View view) {
        carouselViewPager = view.findViewById(R.id.carousel_viewpager);
        layoutDots = view.findViewById(R.id.layout_dots);
        rvHotels = view.findViewById(R.id.rv_hotels);
    }

    private void setupCarousel() {
        List<Integer> carouselImages = new ArrayList<>();
        carouselImages.add(R.drawable.carousel1);
        carouselImages.add(R.drawable.carousel2);
        carouselImages.add(R.drawable.carousel3);
        carouselImages.add(R.drawable.carousel4);
        carouselImages.add(R.drawable.carousel5);

        CarouselAdapter adapter = new CarouselAdapter(carouselImages);
        carouselViewPager.setAdapter(adapter);

        setupDotsIndicator(carouselImages.size());

        carouselViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentDot(position);
            }
        });

        carouselHandler.postDelayed(carouselRunnable, 3000);
    }

    private void setupDotsIndicator(int count) {
        TextView[] dots = new TextView[count];
        layoutDots.removeAllViews();

        for (int i = 0; i < dots.length; i++) {
            dots[i] = new TextView(requireContext());
            dots[i].setText("•");
            dots[i].setTextSize(24);
            dots[i].setTextColor(getResources().getColor(R.color.gray));
            layoutDots.addView(dots[i]);
        }

        if (dots.length > 0) {
            dots[0].setTextColor(getResources().getColor(R.color.blue));
        }
    }

    private void setCurrentDot(int position) {
        int childCount = layoutDots.getChildCount();
        for (int i = 0; i < childCount; i++) {
            TextView dot = (TextView) layoutDots.getChildAt(i);
            dot.setTextColor(i == position ?
                    getResources().getColor(R.color.blue) :
                    getResources().getColor(R.color.gray));
        }
    }

    private void setupHotelList() {
        hotelList = new ArrayList<>();
        hotelList.add(new Hotel("1", "Hotel Paris", 4.7, "Convenient transportation, clean and hygienic", 120, ""));
        hotelList.add(new Hotel("2", "Eiffel Hotel", 4.8, "Great view, excellent service", 150, ""));
        hotelList.add(new Hotel("3", "Louvre Palace", 4.5, "Luxury accommodation, central location", 200, ""));
        hotelList.add(new Hotel("4", "Champs Hotel", 4.6, "Modern facilities, friendly staff", 130, ""));
        hotelList.add(new Hotel("5", "Seine River Hotel", 4.9, "River view, romantic atmosphere", 180, ""));
        hotelList.add(new Hotel("6", "Montmartre Inn", 4.4, "Artsy neighborhood, cozy rooms", 110, ""));
        hotelList.add(new Hotel("7", "Printemps Hotel", 4.7, "Central location, shopping nearby", 140, ""));
        hotelList.add(new Hotel("8", "Meininger Hotel", 4.3, "Budget friendly, great value", 90, ""));
        hotelList.add(new Hotel("9", "Terminus Hotel", 4.6, "Near train station, convenient", 125, ""));
        hotelList.add(new Hotel("10", "Terrasse Hotel", 4.8, "Beautiful terrace, amazing views", 190, ""));

        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 2);
        rvHotels.setLayoutManager(layoutManager);

        hotelAdapter = new HotelAdapter(hotelList);
        rvHotels.setAdapter(hotelAdapter);
    }

    @Override
    public void onPause() {
        super.onPause();
        carouselHandler.removeCallbacks(carouselRunnable);
    }

    @Override
    public void onResume() {
        super.onResume();
        carouselHandler.postDelayed(carouselRunnable, 3000);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (carouselHandler != null) {
            carouselHandler.removeCallbacks(carouselRunnable);
        }
    }
}