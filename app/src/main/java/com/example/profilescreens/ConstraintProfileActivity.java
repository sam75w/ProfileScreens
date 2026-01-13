package com.example.profilescreens;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ConstraintProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constraint_profile);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
