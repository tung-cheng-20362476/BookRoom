package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class Rooms extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rooms);

        //choose room
        Spinner spinner = findViewById(R.id.spinner_rooms);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.array_rooms,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) return;
                String room = parent.getItemAtPosition(position).toString();
                Intent i = new Intent(Rooms.this, RoomDate.class);
                i.putExtra("room", room);
                startActivity(i);
                spinner.setSelection(0);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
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
