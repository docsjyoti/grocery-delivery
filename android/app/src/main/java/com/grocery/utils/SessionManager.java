package com.grocery.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import com.google.gson.Gson;
import com.grocery.data.model.User;

/** Encrypted session storage for tokens and user data. */
public class SessionManager {

    private static final String PREFS_NAME    = "grocery_prefs";
    private static final String KEY_TOKEN     = "access_token";
    private static final String KEY_REFRESH   = "refresh_token";
    private static final String KEY_USER      = "user_json";

    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    public SessionManager(Context context) {
        SharedPreferences p;
        try {
            String masterKey = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);
            p = EncryptedSharedPreferences.create(PREFS_NAME, masterKey, context,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        } catch (Exception e) {
            p = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        }
        prefs = p;
    }

    public void saveTokens(String access, String refresh) {
        prefs.edit().putString(KEY_TOKEN, access).putString(KEY_REFRESH, refresh).apply();
    }

    public void saveUser(User user) {
        prefs.edit().putString(KEY_USER, gson.toJson(user)).apply();
    }

    public String getAccessToken()  { return prefs.getString(KEY_TOKEN, null); }
    public String getRefreshToken() { return prefs.getString(KEY_REFRESH, null); }

    public User getUser() {
        String json = prefs.getString(KEY_USER, null);
        return json != null ? gson.fromJson(json, User.class) : null;
    }

    public boolean isLoggedIn() { return getAccessToken() != null; }

    public void clearSession() {
        prefs.edit().clear().apply();
    }
}
