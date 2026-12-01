package com.example.geeksforgeeksswipegesturedemo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the ViewPager2 in the layout
        ViewPager2 viewPager = findViewById(R.id.viewpager);

        // Create the adapter
        SimpleFragmentStateAdapter adapter = new SimpleFragmentStateAdapter(this);

        // Attach the adapter to the ViewPager
        viewPager.setAdapter(adapter);
    }
}