package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CalendarView;
import androidx.appcompat.app.AppCompatActivity;

public class RoomDate extends AppCompatActivity {
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.roomdate);

            String room = getIntent().getStringExtra("room");

            //back button
            findViewById(R.id.tap_back_room).setOnClickListener(v -> finish());

            CalendarView calendar = findViewById(R.id.calendar);
            calendar.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
                String date = dayOfMonth + "/" + (month + 1) + "/" + year;

                // save room and date to next page
                Intent i = new Intent(RoomDate.this, RoomTime.class);
                i.putExtra("room", room);
                i.putExtra("date", date);
                startActivity(i);
            });


            // navigation bar actions
            findViewById(R.id.nav_home).setOnClickListener(v -> {
                startActivity(new Intent(this, Homepage.class));
            });
            findViewById(R.id.nav_rooms).setOnClickListener(v -> {
            });
            findViewById(R.id.nav_my).setOnClickListener(v -> {
                startActivity(new Intent(this, My.class));
            });
            findViewById(R.id.nav_request).setOnClickListener(v -> {
                startActivity(new Intent(this, Request.class));
            });
        }
}