package com.example.kenya29614_modulec2;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.List;
import com.example.kenya29614_modulec2.R;
import com.example.kenya29614_modulec2.adapters.HotelAdapter;
import com.example.kenya29614_modulec2.models.Hotel;
import com.example.kenya29614_modulec2.network.ApiClient;

public class HotelFragment extends Fragment {
    private EditText etSearch, etStartDate, etEndDate;
    private Button btnSearch;
    private RecyclerView rvHotels;
    private HotelAdapter hotelAdapter;
    private List<Hotel> hotelList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hotel, container, false);

        initializeViews(view);
        setupDatePickers();
        setupRecyclerView();
        loadHotels();

        return view;
    }

    private void initializeViews(View view) {
        etSearch = view.findViewById(R.id.et_search);
        etStartDate = view.findViewById(R.id.et_start_date);
        etEndDate = view.findViewById(R.id.et_end_date);
        btnSearch = view.findViewById(R.id.btn_search);
        rvHotels = view.findViewById(R.id.rv_hotels);

        btnSearch.setOnClickListener(v -> searchHotels());
    }

    private void setupDatePickers() {
        Calendar calendar = Calendar.getInstance();

        etStartDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    requireContext(),
                    (view, year, month, dayOfMonth) -> {
                        String date = year + "-" + (month + 1) + "-" + dayOfMonth;
                        etStartDate.setText(date);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.show();
        });

        etEndDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    requireContext(),
                    (view, year, month, dayOfMonth) -> {
                        String date = year + "-" + (month + 1) + "-" + dayOfMonth;
                        etEndDate.setText(date);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.show();
        });
    }

    private void setupRecyclerView() {
        rvHotels.setLayoutManager(new GridLayoutManager(getContext(), 2));
        hotelAdapter = new HotelAdapter(hotelList);
        rvHotels.setAdapter(hotelAdapter);
    }

    private void loadHotels() {
        // Load hotels from server
        ApiClient.getHotels(new ApiClient.HotelCallback() {
            @Override
            public void onSuccess(List<Hotel> hotels) {
                hotelList = hotels;
                hotelAdapter.updateData(hotelList);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(getContext(), "Error loading hotels: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void searchHotels() {
        String query = etSearch.getText().toString();
        String startDate = etStartDate.getText().toString();
        String endDate = etEndDate.getText().toString();

        ApiClient.searchHotels(query, startDate, endDate, new ApiClient.HotelCallback() {
            @Override
            public void onSuccess(List<Hotel> hotels) {
                hotelList = hotels;
                hotelAdapter.updateData(hotelList);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(getContext(), "Search error: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}