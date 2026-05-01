// File: app/src/main/java/com/example/gaminghub/MusicService.java
package com.example.gaminghub;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import androidx.annotation.Nullable;

public class MusicService extends Service {

    private MediaPlayer mediaPlayer;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize the MediaPlayer with your music file
        mediaPlayer = MediaPlayer.create(this, R.raw.music); // IMPORTANT: Make sure you have a 'music.mp3' (or similar) in your 'res/raw' folder.
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true); // Set music to loop continuously
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
        // Ensures the service does not get restarted automatically by the system
        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release(); // Release resources
            mediaPlayer = null;
        }
    }
}
