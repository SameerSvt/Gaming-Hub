// File: app/src/main/java/com/example/gaminghub/MyApplication.java
package com.example.gaminghub;

import android.app.Application;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

public class MyApplication extends Application implements LifecycleObserver {

    @Override
    public void onCreate() {
        super.onCreate();
        // Load the saved music preference as soon as the app process starts
        MusicManager.getInstance().loadMusicState(this);

        // Add a lifecycle observer to the entire application process
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppForegrounded() {
        // App came to foreground
        // The startMusic method internally checks if music should be playing based on user preference
        MusicManager.getInstance().startMusic(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackgrounded() {
        // App went to background
        // We stop the service to pause the music.
        // It will be correctly restarted if the app returns to the foreground and the music setting is "on".
        MusicManager.getInstance().stopMusic(this);
    }
}
