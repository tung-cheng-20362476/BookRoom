package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;


public class Homepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.homepage);

        String usertype_name = getString(R.string.usertype_name);  //  TURN INTO Login putExtra IN ASSESSMENT 2

        // define date
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH);
        // return usertype, name and today
        String today = sdf.format(new Date()).toUpperCase(Locale.ENGLISH);
        TextView Usertype_today = findViewById(R.id.textView_usertype_today);
        Usertype_today.setText(getString(R.string.textView_usertype_today, usertype_name, today));

        // return usertype, name for welcome back header
        TextView welcomeBack = findViewById(R.id.textView_welcomeback);
        welcomeBack.setText(getString(R.string.textView_welcome_back, usertype_name));

        // button action- goto My
        View nextBooking = findViewById(R.id.nextbooking);
        nextBooking.setOnClickListener(v -> {
            Intent intent = new Intent(Homepage.this, My.class);
            startActivity(intent);
        });

        // button action- goto Rooms
        findViewById(R.id.btn_available_rooms).setOnClickListener(v -> {
            startActivity(new Intent(this, Rooms.class));
        });

        // navigation bar actions
        findViewById(R.id.nav_home).setOnClickListener(v -> {
        });
        findViewById(R.id.nav_rooms).setOnClickListener(v -> {
            startActivity(new Intent(this, Rooms.class));
        });
        findViewById(R.id.nav_my).setOnClickListener(v -> {
            startActivity(new Intent(this, My.class));
        });
        findViewById(R.id.nav_request).setOnClickListener(v -> {
            startActivity(new Intent(this, Request.class));
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.homepage), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}