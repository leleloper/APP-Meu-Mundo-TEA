package com.example.meumundotea;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

public class ThemeHelper {
    private static final String PREF_NAME = "theme_prefs";
    private static final String KEY_IS_SENSORIAL = "is_sensorial_mode";

    public static void setSensorialMode(Context context, boolean isEnabled) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        // Usamos commit() para garantir que a mudança seja salva na hora
        prefs.edit().putBoolean(KEY_IS_SENSORIAL, isEnabled).commit();
    }

    public static boolean isSensorialMode(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_IS_SENSORIAL, false);
    }

    public static void applyTheme(Activity activity) {
        if (isSensorialMode(activity)) {
            activity.setTheme(R.style.Theme_MeuMundoTea_Sensorial);
        } else {
            activity.setTheme(R.style.Theme_MeuMundoTea);
        }
    }
}