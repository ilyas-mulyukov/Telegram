package org.telegram.messenger;

import android.app.Activity;
import android.content.SharedPreferences;

/**
 * Settings for the free (non-Premium) translation providers added by this fork. Premium users keep
 * using Telegram's own translation; everyone else is translated through the provider chosen here.
 */
public class TranslateConfig {

    private static final Object sync = new Object();
    private static boolean configLoaded;

    public static final String PROVIDER_GOOGLE = "google";
    public static final String PROVIDER_YANDEX = "yandex";
    public static final String PROVIDER_MICROSOFT = "microsoft";
    public static final String PROVIDER_DEEPL = "deepl";
    public static final String PROVIDER_YOUDAO = "youdao";
    public static final String PROVIDER_BAIDU = "baidu";
    public static final String PROVIDER_SOGOU = "sogou";
    public static final String PROVIDER_TENCENT = "tencent";
    public static final String PROVIDER_LINGO = "lingo";

    public static final String[] PROVIDERS = {
        PROVIDER_GOOGLE, PROVIDER_YANDEX, PROVIDER_MICROSOFT, PROVIDER_DEEPL,
        PROVIDER_YOUDAO, PROVIDER_BAIDU, PROVIDER_SOGOU, PROVIDER_TENCENT, PROVIDER_LINGO
    };

    public static String provider = PROVIDER_GOOGLE;
    public static String targetLanguage = "app";
    public static String sourceLanguage = "auto";

    public static void loadConfig() {
        synchronized (sync) {
            if (configLoaded) {
                return;
            }
            final SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences("translateconfig", Activity.MODE_PRIVATE);
            provider = preferences.getString("provider", PROVIDER_GOOGLE);
            targetLanguage = preferences.getString("targetLanguage", "app");
            sourceLanguage = preferences.getString("sourceLanguage", "auto");
            configLoaded = true;
        }
    }

    public static String getProvider() {
        loadConfig();
        return provider;
    }

    public static void setProvider(String value) {
        loadConfig();
        provider = value;
        ApplicationLoader.applicationContext.getSharedPreferences("translateconfig", Activity.MODE_PRIVATE)
            .edit().putString("provider", value).apply();
    }

    public static String getTargetLanguage() {
        loadConfig();
        return targetLanguage;
    }

    public static void setTargetLanguage(String value) {
        loadConfig();
        targetLanguage = value;
        ApplicationLoader.applicationContext.getSharedPreferences("translateconfig", Activity.MODE_PRIVATE)
            .edit().putString("targetLanguage", value).apply();
    }

    public static String getSourceLanguage() {
        loadConfig();
        return sourceLanguage;
    }

    public static void setSourceLanguage(String value) {
        loadConfig();
        sourceLanguage = value;
        ApplicationLoader.applicationContext.getSharedPreferences("translateconfig", Activity.MODE_PRIVATE)
            .edit().putString("sourceLanguage", value).apply();
    }

    public static CharSequence getProviderName(String key) {
        if (key != null) {
            switch (key) {
                case PROVIDER_YANDEX: return "Yandex";
                case PROVIDER_MICROSOFT: return "Microsoft";
                case PROVIDER_DEEPL: return "DeepL";
                case PROVIDER_YOUDAO: return "Youdao";
                case PROVIDER_BAIDU: return "Baidu";
                case PROVIDER_SOGOU: return "Sogou";
                case PROVIDER_TENCENT: return "Tencent";
                case PROVIDER_LINGO: return "Lingocloud";
            }
        }
        return "Google";
    }
}
