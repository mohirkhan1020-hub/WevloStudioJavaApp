package com.wevlo.studio;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.wevlo.studio.databinding.ActivityMainBinding;
import com.wevlo.studio.ui.fragments.*;
import com.wevlo.studio.utils.WevloStorage;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding b;
    private WevloStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        storage = new WevloStorage(this);
        storage.setDark(storage.isDark());
        super.onCreate(savedInstanceState);

        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        b.btnToggleTheme.setOnClickListener(v -> {
            storage.setDark(!storage.isDark());
            recreate();
        });

        if (savedInstanceState == null) {
            openTab(R.id.tab_dash);
        }

        b.bottomNav.setOnItemSelectedListener(item -> {
            openTab(item.getItemId());
            return true;
        });
    }

    public void openTab(int id) {
        Fragment f;
        if (id == R.id.tab_gh_ide) {
            b.topBar.setTitle("  GitHub IDE & Build");
            f = new GitHubIdeFragment();
        } else if (id == R.id.tab_projects) {
            b.topBar.setTitle("  My Projects");
            f = new ProjectsFragment();
        } else if (id == R.id.tab_settings) {
            b.topBar.setTitle("  Settings & Keys");
            f = new SettingsFragment();
        } else {
            b.topBar.setTitle("  Dashboard");
            f = new DashboardFragment();
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.main_container, f).commit();
    }
}
