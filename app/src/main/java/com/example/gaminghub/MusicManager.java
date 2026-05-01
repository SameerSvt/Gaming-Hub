// File: app/src/main/java/com/example/gaminghub/MusicManager.java
package com.example.gaminghub;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class MusicManager {
    private static MusicManager instance;
    private boolean isMusicOn;

    private static final String PREFS_NAME = "MusicPrefs";
    private static final String MUSIC_ON_KEY = "isMusicOn";

    private MusicManager() {}

    public static synchronized MusicManager getInstance() {
        if (instance == null) {
            instance = new MusicManager();
        }
        return instance;
    }

    // Load the music state from SharedPreferences
    public void loadMusicState(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        // Check if the preference key exists.
        // If it doesn't, it's the first time, so default to 'true' (music on).
        if (prefs.contains(MUSIC_ON_KEY)) {
            isMusicOn = prefs.getBoolean(MUSIC_ON_KEY, false);
        } else {
            // First time ever running the app, so music should be on by default.
            isMusicOn = true;
            setMusicOn(context, true); // Save this default "on" state
        }
    }

    public boolean isMusicOn() {
        return isMusicOn;
    }

    // Update the state and save it to SharedPreferences
    public void setMusicOn(Context context, boolean musicOn) {
        isMusicOn = musicOn;
        SharedPreferences.Editor editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putBoolean(MUSIC_ON_KEY, musicOn);
        editor.apply();
    }

    public void startMusic(Context context) {
        // Only start the service if music is supposed to be on
        if (isMusicOn) {
            context.startService(new Intent(context, MusicService.class));
        }
    }

    public void stopMusic(Context context) {
        // This will stop the service regardless of the isMusicOn flag,
        // which is what we want when the app goes to the background.
        context.stopService(new Intent(context, MusicService.class));
    }
}
