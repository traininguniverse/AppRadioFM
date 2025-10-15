package com.example.appradiofm;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import java.io.IOException;

public class RadioPlayerService extends Service {
    private static final String CHANNEL_ID = "RadioPlayerChannel";
    private static final int NOTIFICATION_ID = 1;
    
    private MediaPlayer mediaPlayer;
    private final IBinder binder = new RadioBinder();
    private String currentStationName = "";
    private boolean isPlaying = false;
    private PlayerListener playerListener;

    public interface PlayerListener {
        void onPlaybackStarted();
        void onPlaybackStopped();
        void onError(String error);
    }

    public class RadioBinder extends Binder {
        RadioPlayerService getService() {
            return RadioPlayerService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    public void setPlayerListener(PlayerListener listener) {
        this.playerListener = listener;
    }

    public void playStation(String url, String stationName) {
        currentStationName = stationName;
        
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(
            new AudioAttributes.Builder()
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .build()
        );

        try {
            mediaPlayer.setDataSource(url);
            mediaPlayer.prepareAsync();
            
            mediaPlayer.setOnPreparedListener(mp -> {
                mp.start();
                isPlaying = true;
                startForeground(NOTIFICATION_ID, createNotification());
                if (playerListener != null) {
                    playerListener.onPlaybackStarted();
                }
            });

            mediaPlayer.setOnErrorListener((mp, what, extra) -> {
                isPlaying = false;
                if (playerListener != null) {
                    playerListener.onError("Błąd odtwarzania strumienia");
                }
                return true;
            });

        } catch (IOException e) {
            if (playerListener != null) {
                playerListener.onError("Nie można połączyć ze stacją: " + e.getMessage());
            }
        }
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        isPlaying = false;
        stopForeground(true);
        if (playerListener != null) {
            playerListener.onPlaybackStopped();
        }
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public String getCurrentStationName() {
        return currentStationName;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Radio Player",
                NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription("Radio FM Player Service");
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private Notification createNotification() {
        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
            this, 0, notificationIntent, 
            PendingIntent.FLAG_IMMUTABLE
        );

        return new NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Radio FM")
            .setContentText("Odtwarzanie: " + currentStationName)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentIntent(pendingIntent)
            .build();
    }
}

