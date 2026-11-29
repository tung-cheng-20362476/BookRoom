package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;


public class Request extends AppCompatActivity {

    public static String lastRequest = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.request);

        ListView listview_request;

        //adapterView
        listview_request = findViewById(R.id.listview);

        View header = getLayoutInflater().inflate(R.layout.request_list_header, listview_request, false);
        listview_request.addHeaderView(header);

        findViewById(R.id.tv_view_my_bookings).setOnClickListener(v ->
                startActivity(new Intent(this, My.class)));

        //data source
        String[] request_record;
        if (lastRequest != null) {
            request_record = new String[]{ lastRequest };
        } else {
            request_record = new String[]{
                    "Room G\nEmployee Y\n28 Nov 2026\n10:30–11:00 AM\nStatus: In progress"
            };
        }

        //adapter
        RequestAdapter request_adapter = new RequestAdapter(this, request_record);

        //link Listview with adapter
        listview_request.setAdapter(request_adapter);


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
