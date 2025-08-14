package com.spark.eventmanage;

import android.app.ListActivity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ListActivity extends AppCompatActivity {

    CardView cardAbout, cardContact, cardEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        cardAbout = findViewById(R.id.cardAbout);
        cardContact = findViewById(R.id.cardContact);
        cardEvents = findViewById(R.id.cardEvents);

        // Open About Us
        cardAbout.setOnClickListener(v -> {
            Intent intent = new Intent(ListActivity.this, ListActivity.class);
            startActivity(intent);
        });

        // Open Contact Us
        cardContact.setOnClickListener(v -> {
            Intent intent = new Intent(ListActivity.this, ListActivity.class);
            startActivity(intent);
        });

        // Open Events
        cardEvents.setOnClickListener(v -> {
            Intent intent = new Intent(ListActivity.this, ListActivity.class);
            startActivity(intent);
        });
    }
}
