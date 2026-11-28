package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.os.Bundle;
//import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Homepage extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.homepage);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.homepage), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get the TextView from the layout
        // TextView textView = findViewById(R.id.textView_Biglogin);

        // Get the value from the Intent
        // Bundle extras = getIntent().getExtras();

        // Set the value of the TextView
        // if (extras != null) {
        //     String value = extras.getString("text");
        //     textView.setText(getString(R.string.textView_welcome_back, value));
        // }
    }
}
