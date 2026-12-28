package org.telegram.messenger.translate;

/**
 * Holds the free translator the app module provides. Translation falls back to it for users
 * without Telegram Premium; Premium users always go through Telegram's own translation.
 */
public class FreeTranslatorRegistry {

    private static FreeTranslator instance;

    public static void set(FreeTranslator translator) {
        instance = translator;
    }

    public static FreeTranslator get() {
        return instance;
    }

    public static boolean isAvailable() {
        return instance != null;
    }
}
