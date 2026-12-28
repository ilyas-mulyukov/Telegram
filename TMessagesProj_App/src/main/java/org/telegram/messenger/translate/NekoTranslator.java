package org.telegram.messenger.translate;

import org.telegram.messenger.TranslateConfig;
import org.telegram.tgnet.TLRPC;

import java.util.concurrent.TimeUnit;

import app.nekogram.translator.AndroidTranslatorConfig;
import app.nekogram.translator.BaseTranslator;
import app.nekogram.translator.BaiduTranslator;
import app.nekogram.translator.DeepLTranslator;
import app.nekogram.translator.GoogleAppTranslator;
import app.nekogram.translator.LingoTranslator;
import app.nekogram.translator.MicrosoftTranslator;
import app.nekogram.translator.Result;
import app.nekogram.translator.SogouTranslator;
import app.nekogram.translator.TranSmartTranslator;
import app.nekogram.translator.YandexTranslator;
import app.nekogram.translator.YouDaoTranslator;
import okhttp3.OkHttpClient;

/**
 * Free translation of a message for users without Telegram Premium, through the providers of the
 * {@code app.nekogram.translator} library. Formatting (entities) is preserved by encoding the text
 * to HTML, translating it and decoding it back.
 */
public class NekoTranslator implements FreeTranslator {

    private static boolean configured;

    private static void ensureConfigured() {
        if (configured) {
            return;
        }
        AndroidTranslatorConfig.setOkhttpClient(new OkHttpClient.Builder()
            .connectTimeout(120, TimeUnit.SECONDS)
            .readTimeout(120, TimeUnit.SECONDS)
            .writeTimeout(120, TimeUnit.SECONDS)
            .build());
        configured = true;
    }

    private static BaseTranslator provider(String type) {
        if (type != null) {
            switch (type) {
                case TranslateConfig.PROVIDER_YANDEX: return YandexTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_MICROSOFT: return MicrosoftTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_DEEPL: return DeepLTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_YOUDAO: return YouDaoTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_BAIDU: return BaiduTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_SOGOU: return SogouTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_TENCENT: return TranSmartTranslator.INSTANCE;
                case TranslateConfig.PROVIDER_LINGO: return LingoTranslator.INSTANCE;
            }
        }
        return GoogleAppTranslator.INSTANCE;
    }

    @Override
    public boolean supportLanguage(String language) {
        ensureConfigured();
        return provider(TranslateConfig.getProvider()).supportLanguage(language);
    }

    @Override
    public java.util.List<String> getLanguages() {
        ensureConfigured();
        return new java.util.ArrayList<>(provider(TranslateConfig.getProvider()).getTargetLanguages());
    }

    @Override
    public TLRPC.TL_textWithEntities translate(TLRPC.TL_textWithEntities source, String toLanguage) throws Exception {
        ensureConfigured();
        final BaseTranslator translator = provider(TranslateConfig.getProvider());
        String fromLanguage = TranslateConfig.getSourceLanguage();
        if ("auto".equals(fromLanguage)) {
            fromLanguage = null;
        }
        final String html = TranslationEntities.encode(source, TranslationEntities.Format.ID);
        final Result result = translator.translateSync(html, fromLanguage, toLanguage);
        return TranslationEntities.decode(source, result.getTranslation(), TranslationEntities.Format.ID);
    }
}
