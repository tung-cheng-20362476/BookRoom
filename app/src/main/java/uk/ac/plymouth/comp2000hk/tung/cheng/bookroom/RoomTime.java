package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RoomTime extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.roomtime);

        String room = getIntent().getStringExtra("room");
        String date = getIntent().getStringExtra("date");

        findViewById(R.id.tap_back_date).setOnClickListener(v -> finish());

        TextView tvRoom = findViewById(R.id.tv_room_name);
        if (tvRoom != null && room != null) {
            tvRoom.setText(room);
        }

        Spinner spinnerStart = findViewById(R.id.spinner_start);
        Spinner spinnerEnd = findViewById(R.id.spinner_end);
        TextView tvSummary = findViewById(R.id.tv_time_summary);
        Button btnSubmit = findViewById(R.id.btn_submit_request);

        ArrayAdapter<CharSequence> startAdapter = ArrayAdapter.createFromResource(
                this, R.array.array_start_times, android.R.layout.simple_spinner_item);
        startAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStart.setAdapter(startAdapter);

        ArrayAdapter<CharSequence> endAdapter = ArrayAdapter.createFromResource(
                this, R.array.array_end_times, android.R.layout.simple_spinner_item);
        endAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEnd.setAdapter(endAdapter);

        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String start = spinnerStart.getSelectedItem().toString();
                String end = spinnerEnd.getSelectedItem().toString();
                tvSummary.setText(start + "–" + end);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        spinnerStart.setOnItemSelectedListener(listener);
        spinnerEnd.setOnItemSelectedListener(listener);

        //submit button
        btnSubmit.setOnClickListener(v -> {
            String start = spinnerStart.getSelectedItem().toString();
            String end = spinnerEnd.getSelectedItem().toString();

            //dialog confirm/cancel
            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_confirm_title)
                    .setMessage(room + "\n" + date + "\n" + start + "–" + end)
                    .setNegativeButton(R.string.dialog_cancel, null)
                    .setPositiveButton(R.string.dialog_confirm, (d, w) -> {
                        //save request
                        //only In Progress,need to update all status in ASSESSMENT 2
                            Request.lastRequest = room + "\nEmployee Y\n" + date + "\n"
                                    + start + "–" + end + "\nStatus: In progress";
                            startActivity(new Intent(RoomTime.this, Request.class));
                    })
                    .show();
        });

        // navigation bar
        findViewById(R.id.nav_home).setOnClickListener(v ->
                startActivity(new Intent(this, Homepage.class)));
        findViewById(R.id.nav_rooms).setOnClickListener(v ->
                startActivity(new Intent(this, Rooms.class)));
        findViewById(R.id.nav_my).setOnClickListener(v ->
                startActivity(new Intent(this, My.class)));
        findViewById(R.id.nav_request).setOnClickListener(v ->
                startActivity(new Intent(this, Request.class)));
    }
}