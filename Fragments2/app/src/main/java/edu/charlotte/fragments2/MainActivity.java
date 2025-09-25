package edu.charlotte.fragments2;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements HomeFragment.HomeListener, SettingsFragment.SettingsListener, EduFragment.EduListener{


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        getSupportFragmentManager().beginTransaction()
                .add(R.id.main, new HomeFragment(), "home-fragment")
                .commit();
    }

    @Override
    public void sendUsername(String username) {
        // log or something idk
    }

    @Override
    public void gotoSettings() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SettingsFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void sendProfile(Profile profile) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, ProfileFragment.newInstance(profile))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void gotoEdu() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new EduFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goBackHome() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void sendEduStatus(String edu) {
        HomeFragment homeFragment = (HomeFragment) getSupportFragmentManager().findFragmentByTag("home-fragment");
        homeFragment.setEduStatus(edu);
    }
}