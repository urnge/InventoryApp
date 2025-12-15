package com.example.cit230androidlayouts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/*
    Name: Jeremiah Dela Rosa
    Due Date:
    Assignment: Android Layouts
    Description: Title screen for simple inventory app. Launch activity.
 */
public class TitleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // connect to xml
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_title);

        // button to go to the next screen
        Button btnToItemList = findViewById(R.id.btnToItemList);
        // lambda for going to the next screen
        btnToItemList.setOnClickListener(v -> {
            Intent intent = new Intent(TitleActivity.this, ItemListActivity.class);
            startActivity(intent);
        });
    }
}
