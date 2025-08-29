package com.example.kenya29614_modulec2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.kenya29614_modulec2.R;

public class AccountFragment extends Fragment {
    private Button btnJoinNow;
    private TextView tvLoginPrompt;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_account, container, false);

        initializeViews(view);
        setupClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        btnJoinNow = view.findViewById(R.id.btn_join_now);
        tvLoginPrompt = view.findViewById(R.id.tv_login_prompt);
    }

    private void setupClickListeners() {
        btnJoinNow.setOnClickListener(v -> {
            // Navigate to login fragment
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new LoginFragment())
                    .addToBackStack(null)
                    .commit();
        });
    }
}