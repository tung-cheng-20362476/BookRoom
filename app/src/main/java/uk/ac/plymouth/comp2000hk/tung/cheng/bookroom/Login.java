package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get the TextView from the layout
        TextView textView = findViewById(R.id.textView_login);

        // Get the value from the Intent
        Bundle extras = getIntent().getExtras();

        // Set the value of the TextView
        if (extras != null) {
            String value = extras.getString("text");
            textView.setText("Welcome back " + value);
        }

    }
}