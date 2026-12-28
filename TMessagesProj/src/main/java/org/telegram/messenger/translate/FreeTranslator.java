package org.telegram.messenger.translate;

import org.telegram.tgnet.TLRPC;

import java.util.List;

/**
 * Translation of a message through a free provider, used when the user has no Telegram Premium.
 * The concrete implementation lives in the app module (it needs external translator libraries that
 * are compiled against a newer SDK than the core module).
 */
public interface FreeTranslator {

    /** Translates a message, keeping its formatting. Returns null if the result cannot be trusted. */
    TLRPC.TL_textWithEntities translate(TLRPC.TL_textWithEntities source, String toLanguage) throws Exception;

    boolean supportLanguage(String language);

    /** Language codes the current provider can translate into. */
    List<String> getLanguages();
}
