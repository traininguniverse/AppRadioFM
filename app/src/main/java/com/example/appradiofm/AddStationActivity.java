package com.example.appradiofm;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddStationActivity extends AppCompatActivity {
    
    private EditText nameEditText;
    private EditText urlEditText;
    private Button saveButton;
    private StationManager stationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_station);

        stationManager = new StationManager(this);
        
        nameEditText = findViewById(R.id.nameEditText);
        urlEditText = findViewById(R.id.urlEditText);
        saveButton = findViewById(R.id.saveButton);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Dodaj stację");
        }

        saveButton.setOnClickListener(v -> saveStation());
    }

    private void saveStation() {
        String name = nameEditText.getText().toString().trim();
        String url = urlEditText.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Wprowadź nazwę stacji", Toast.LENGTH_SHORT).show();
            return;
        }

        if (url.isEmpty()) {
            Toast.makeText(this, "Wprowadź URL strumienia", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            Toast.makeText(this, "URL musi zaczynać się od http:// lub https://", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioStation station = new RadioStation(name, url);
        stationManager.addStation(station);
        
        Toast.makeText(this, "Dodano stację: " + name, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}

