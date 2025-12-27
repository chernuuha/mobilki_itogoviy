package com.example.projectkostin;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "LuxeSession";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_LOGIN = "login"; // email или телефон

    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(String login) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_LOGIN, login);
        editor.apply();
    }

    public void logout() {
        editor.clear().apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getLogin() {
        return pref.getString(KEY_LOGIN, "");
    }
}