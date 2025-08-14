package com.spark.eventmanage;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EventListActivity extends AppCompatActivity {

    Button bookEvent1, bookEvent2, bookEvent3, bookEvent4, bookEvent5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);

        // Initialize buttons
        bookEvent1 = findViewById(R.id.bookEvent1);
        bookEvent2 = findViewById(R.id.bookEvent2);
        bookEvent3 = findViewById(R.id.bookEvent3);
        bookEvent4 = findViewById(R.id.bookEvent4);
        bookEvent5 = findViewById(R.id.bookEvent5);

        // Set listeners
        bookEvent1.setOnClickListener(v -> showBookingMessage("Tech Fest"));
        bookEvent2.setOnClickListener(v -> showBookingMessage("Cultural Night"));
        bookEvent3.setOnClickListener(v -> showBookingMessage("Sports Meet"));
        bookEvent4.setOnClickListener(v -> showBookingMessage("Workshop"));
        bookEvent5.setOnClickListener(v -> showBookingMessage("Annual Day"));
    }

    private void showBookingMessage(String eventName) {
        Toast.makeText(this, "Booking started for " + eventName, Toast.LENGTH_SHORT).show();

        // Later, you can start booking activity here
        // Intent intent = new Intent(this, BookingActivity.class);
        // intent.putExtra("eventName", eventName);
        // startActivity(intent);
    }
}
