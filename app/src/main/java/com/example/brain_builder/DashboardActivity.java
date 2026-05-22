package com.example.brain_builder;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId") // Suppressing warning for missing ID, use caution
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable the edge-to-edge feature (making the app content fill the screen)
        EdgeToEdge.enable(this);

        // Set the content view to the dashboard layout
        setContentView(R.layout.activity_dashboard);

        // Ensure that the content doesn't get hidden beneath system UI like the status bar and navigation bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            // Get the insets for system bars (status bar, navigation bar)
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            // Apply padding to the view to avoid content being hidden under system bars
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            // Return the insets to continue handling them
            return insets;
        });
    }
}
