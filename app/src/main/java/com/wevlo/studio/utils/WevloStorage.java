package com.wevlo.studio.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class WevloStorage {
    private final SharedPreferences sp;

    public WevloStorage(Context ctx) {
        sp = ctx.getSharedPreferences("wevlo_studio_store", Context.MODE_PRIVATE);
    }

    public boolean isDark() { return sp.getBoolean("wevlo_theme_dark", false); }
    public void setDark(boolean dark) {
        sp.edit().putBoolean("wevlo_theme_dark", dark).apply();
        AppCompatDelegate.setDefaultNightMode(dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }

    public String getGhToken() { return sp.getString("wevlo_gh_token", ""); }
    public void setGhToken(String v) { sp.edit().putString("wevlo_gh_token", v).apply(); }

    public String getGhUser() { return sp.getString("wevlo_gh_user", "mohirkhan1020-hub"); }
    public void setGhUser(String v) { sp.edit().putString("wevlo_gh_user", v).apply(); }

    public String getActiveRepo() { return sp.getString("wevlo_active_repo", "mohirkhan1020-hub/WevloAndroidApp"); }
    public void setActiveRepo(String v) { sp.edit().putString("wevlo_active_repo", v).apply(); }

    public String getVersionName() { return sp.getString("wevlo_ver_name", "1.0.1"); }
    public void setVersionName(String v) { sp.edit().putString("wevlo_ver_name", v).apply(); }

    public int getVersionCode() { return sp.getInt("wevlo_ver_code", 2); }
    public void setVersionCode(int v) { sp.edit().putInt("wevlo_ver_code", v).apply(); }

    public String getKeystoreSeed() { return sp.getString("wevlo_ks_seed", "wevlo_ks_seed_wevlokey_persistent"); }

    public void bumpVersion() {
        int next = getVersionCode() + 1;
        setVersionCode(next);
        setVersionName("1.0." + (next - 1));
    }
}
