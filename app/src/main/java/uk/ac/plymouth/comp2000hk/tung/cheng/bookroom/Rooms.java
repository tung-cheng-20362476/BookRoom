package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Rooms extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rooms);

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
