package com.example.kenya29614_modulec2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.kenya29614_modulec2.R;
import com.example.kenya29614_modulec2.models.User;
import com.example.kenya29614_modulec2.network.ApiClient;

public class LoginFragment extends Fragment {
    private EditText etEmail, etPassword;
    private Button btnSignIn;
    private ImageView ivPasswordToggle;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        initializeViews(view);
        setupClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        etEmail = view.findViewById(R.id.et_email);
        etPassword = view.findViewById(R.id.et_password);
        btnSignIn = view.findViewById(R.id.btn_sign_in);
        ivPasswordToggle = view.findViewById(R.id.iv_password_toggle);
    }

    private void setupClickListeners() {
        ivPasswordToggle.setOnClickListener(v -> {
            // Toggle password visibility
        });

        btnSignIn.setOnClickListener(v -> {
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            loginUser(email, password);
        });
    }

    private void loginUser(String email, String password) {
        ApiClient.loginUser(email, password, new ApiClient.UserCallback() {
            @Override
            public void onSuccess(User user) {
                // Navigate to account page
                Toast.makeText(getContext(), "Login successful", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(getContext(), "Login failed: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}