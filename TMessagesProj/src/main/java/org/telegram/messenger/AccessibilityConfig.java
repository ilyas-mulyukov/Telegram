package org.telegram.messenger;

import android.app.Activity;
import android.content.SharedPreferences;

/**
 * Settings for the accessibility features added by this fork. Kept in their own preferences file
 * so the list of accessibility options can grow without touching the main config.
 */
public class AccessibilityConfig {

    private static final Object sync = new Object();
    private static boolean configLoaded;

    // whether the kind of a chat (group, channel, bot) is read out before its name in the chat list
    public static boolean showChatType = false;
    // whether a pinned chat says so in the chat list
    public static boolean showPinnedChats = true;
    // whether a chat without notifications says so in the chat list
    public static boolean showMutedChats = true;

    public static void loadConfig() {
        synchronized (sync) {
            if (configLoaded) {
                return;
            }
            final SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences("accessibilityconfig", Activity.MODE_PRIVATE);
            showChatType = preferences.getBoolean("showChatType", false);
            showPinnedChats = preferences.getBoolean("showPinnedChats", true);
            showMutedChats = preferences.getBoolean("showMutedChats", true);
            configLoaded = true;
        }
    }

    public static boolean isShowChatType() {
        loadConfig();
        return showChatType;
    }

    public static void setShowChatType(boolean value) {
        loadConfig();
        showChatType = value;
        ApplicationLoader.applicationContext.getSharedPreferences("accessibilityconfig", Activity.MODE_PRIVATE)
            .edit().putBoolean("showChatType", value).apply();
    }

    public static void toggleShowChatType() {
        setShowChatType(!isShowChatType());
    }

    public static boolean isShowPinnedChats() {
        loadConfig();
        return showPinnedChats;
    }

    public static void setShowPinnedChats(boolean value) {
        loadConfig();
        showPinnedChats = value;
        ApplicationLoader.applicationContext.getSharedPreferences("accessibilityconfig", Activity.MODE_PRIVATE)
            .edit().putBoolean("showPinnedChats", value).apply();
    }

    public static void toggleShowPinnedChats() {
        setShowPinnedChats(!isShowPinnedChats());
    }

    public static boolean isShowMutedChats() {
        loadConfig();
        return showMutedChats;
    }

    public static void setShowMutedChats(boolean value) {
        loadConfig();
        showMutedChats = value;
        ApplicationLoader.applicationContext.getSharedPreferences("accessibilityconfig", Activity.MODE_PRIVATE)
            .edit().putBoolean("showMutedChats", value).apply();
    }

    public static void toggleShowMutedChats() {
        setShowMutedChats(!isShowMutedChats());
    }
}
