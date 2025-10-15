package com.example.appradiofm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity implements StationAdapter.OnStationClickListener {
    
    private RecyclerView recyclerView;
    private StationAdapter adapter;
    private FloatingActionButton fabAdd;
    private TextView nowPlayingText;
    private FloatingActionButton fabStop;
    private TextView emptyView;
    
    private StationManager stationManager;
    private RadioPlayerService playerService;
    private boolean serviceBound = false;
    
    private ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            RadioPlayerService.RadioBinder binder = (RadioPlayerService.RadioBinder) service;
            playerService = binder.getService();
            serviceBound = true;
            
            playerService.setPlayerListener(new RadioPlayerService.PlayerListener() {
                @Override
                public void onPlaybackStarted() {
                    runOnUiThread(() -> updateNowPlaying());
                }

                @Override
                public void onPlaybackStopped() {
                    runOnUiThread(() -> updateNowPlaying());
                }

                @Override
                public void onError(String error) {
                    runOnUiThread(() -> {
                        Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
                        updateNowPlaying();
                    });
                }
            });
            
            updateNowPlaying();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            serviceBound = false;
            playerService = null;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        stationManager = new StationManager(this);
        
        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);
        nowPlayingText = findViewById(R.id.nowPlayingText);
        fabStop = findViewById(R.id.fabStop);
        emptyView = findViewById(R.id.emptyView);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadStations();
        
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddStationActivity.class);
            startActivity(intent);
        });
        
        fabStop.setOnClickListener(v -> stopPlayback());
        
        Intent serviceIntent = new Intent(this, RadioPlayerService.class);
        bindService(serviceIntent, serviceConnection, Context.BIND_AUTO_CREATE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStations();
        updateNowPlaying();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (serviceBound) {
            unbindService(serviceConnection);
            serviceBound = false;
        }
    }

    private void loadStations() {
        List<RadioStation> stations = stationManager.loadStations();
        
        if (stations.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
        
        if (adapter == null) {
            adapter = new StationAdapter(stations, this);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateStations(stations);
        }
    }

    @Override
    public void onPlayClick(RadioStation station) {
        if (serviceBound && playerService != null) {
            playerService.playStation(station.getUrl(), station.getName());
            Toast.makeText(this, "Odtwarzanie: " + station.getName(), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Usługa odtwarzacza nie jest dostępna", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDeleteClick(RadioStation station) {
        new AlertDialog.Builder(this)
            .setTitle("Usuń stację")
            .setMessage("Czy na pewno chcesz usunąć stację \"" + station.getName() + "\"?")
            .setPositiveButton("Usuń", (dialog, which) -> {
                stationManager.removeStation(station.getId());
                loadStations();
                Toast.makeText(this, "Usunięto stację", Toast.LENGTH_SHORT).show();
            })
            .setNegativeButton("Anuluj", null)
            .show();
    }

    private void stopPlayback() {
        if (serviceBound && playerService != null) {
            playerService.stop();
            Toast.makeText(this, "Zatrzymano odtwarzanie", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateNowPlaying() {
        if (serviceBound && playerService != null && playerService.isPlaying()) {
            nowPlayingText.setText("Teraz odtwarzane: " + playerService.getCurrentStationName());
            nowPlayingText.setVisibility(View.VISIBLE);
            fabStop.setVisibility(View.VISIBLE);
        } else {
            nowPlayingText.setVisibility(View.GONE);
            fabStop.setVisibility(View.GONE);
        }
    }
}

