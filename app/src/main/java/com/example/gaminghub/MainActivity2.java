package com.example.gaminghub;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.gaminghub.databinding.ActivityMain2Binding;
import com.google.android.material.navigation.NavigationView;

public class MainActivity2 extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMain2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Toolbar toolbar = binding.appBarMain.toolbar;
        setSupportActionBar(toolbar);

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;

        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_teamMembers, R.id.nav_aboutUs, R.id.nav_feedback)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_activity2, menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        // Update the icon state every time the menu is displayed
        MenuItem musicToggle = menu.findItem(R.id.action_toggle_music);
        if (musicToggle != null) {
            updateMusicIcon(musicToggle);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_toggle_music) {
            toggleMusic(item);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void toggleMusic(MenuItem item) {
        MusicManager musicManager = MusicManager.getInstance();
        if (musicManager.isMusicOn()) {
            // If music is ON, turn it OFF
            musicManager.setMusicOn(getApplicationContext(), false);
            musicManager.stopMusic(getApplicationContext());
        } else {
            // If music is OFF, turn it ON
            musicManager.setMusicOn(getApplicationContext(), true);
            musicManager.startMusic(getApplicationContext());
        }
        // Update the icon to reflect the new state
        updateMusicIcon(item);
    }

    private void updateMusicIcon(MenuItem item) {
        // The state is now reliably sourced from the MusicManager
        if (MusicManager.getInstance().isMusicOn()) {
            // Be sure you have these drawables in your 'res/drawable' folder
            item.setIcon(R.drawable.ic_volume_on);
        } else {
            item.setIcon(R.drawable.ic_volume_off);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}
