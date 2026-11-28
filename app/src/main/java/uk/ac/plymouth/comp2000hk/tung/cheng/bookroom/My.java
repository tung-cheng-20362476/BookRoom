package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class My extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.my);


        ListView listview;


        //adapterView
        listview = findViewById(R.id.listview);

        View header = getLayoutInflater().inflate(R.layout.my_list_header, listview, false);
        listview.addHeaderView(header);

        //data source - string array
        String[] meeting_history = {
                "Room A\n24 Nov 2026\n3:00–3:30 PM",
                "Room B\n1 Nov 2026\n4:00–4:30 PM"

        };

        //adapter
        MyCustomAdapter adapter = new MyCustomAdapter(this, meeting_history);

        //link Listview with adapter
        listview.setAdapter(adapter);

        listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                Toast.makeText(My.this,
                        "You selected " + meeting_history[i], Toast.LENGTH_SHORT).show();
            }
        });

        // navigation bar actions
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, Homepage.class));
        });
        findViewById(R.id.nav_rooms).setOnClickListener(v -> {
            startActivity(new Intent(this, Rooms.class));
        });
        findViewById(R.id.nav_my).setOnClickListener(v -> {
        });
        findViewById(R.id.nav_request).setOnClickListener(v -> {
            startActivity(new Intent(this, Request.class));
        });

    }
}
