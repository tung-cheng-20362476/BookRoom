package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Request extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.request);

        // navigation bar actions
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, Homepage.class));
        });
        findViewById(R.id.nav_rooms).setOnClickListener(v -> {
            startActivity(new Intent(this, Rooms.class));
        });
        findViewById(R.id.nav_my).setOnClickListener(v -> {
            startActivity(new Intent(this, My.class));
        });
        findViewById(R.id.nav_request).setOnClickListener(v -> {
        });
    }
}
