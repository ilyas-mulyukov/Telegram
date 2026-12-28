package org.telegram.ui;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.R;
import org.telegram.messenger.TranslateConfig;
import org.telegram.messenger.translate.FreeTranslator;
import org.telegram.messenger.translate.FreeTranslatorRegistry;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Settings for the free translation providers used by users without Telegram Premium. */
public class TranslatorSettingsActivity extends UniversalFragment {

    private static final int ID_PROVIDER = 1;
    private static final int ID_TARGET = 2;
    private static final int ID_SOURCE = 3;

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);
        fragmentView = super.createView(context);
        listView.setSections();
        listView.setSectionsDrawBackground(true);
        return fragmentView;
    }

    @Override
    protected RecyclerListView getListViewForSimpleGlass() {
        return listView;
    }

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.TranslatorSettings);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader(getString(R.string.TranslatorSettings)));
        items.add(UItem.asButton(ID_PROVIDER, getString(R.string.TranslationProvider), TranslateConfig.getProviderName(TranslateConfig.getProvider())));
        items.add(UItem.asButton(ID_TARGET, getString(R.string.TranslationTarget), languageLabel(TranslateConfig.getTargetLanguage())));
        items.add(UItem.asButton(ID_SOURCE, getString(R.string.TranslationSource), languageLabel(TranslateConfig.getSourceLanguage())));
        items.add(UItem.asShadow(getString(R.string.TranslationProviderInfo)));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_PROVIDER) {
            showProviderSelector();
        } else if (item.id == ID_TARGET) {
            showLanguageSelector(true);
        } else if (item.id == ID_SOURCE) {
            showLanguageSelector(false);
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    private CharSequence languageLabel(String code) {
        if ("app".equals(code)) {
            return getString(R.string.TranslatorTargetApp);
        }
        if ("auto".equals(code)) {
            return getString(R.string.TranslatorSourceAuto);
        }
        if (TextUtils.isEmpty(code)) {
            return "";
        }
        final Locale locale = Locale.forLanguageTag(code);
        final String name = locale.getDisplayName();
        return TextUtils.isEmpty(name) ? code : name;
    }

    private void showProviderSelector() {
        final Context context = getParentActivity();
        if (context == null) {
            return;
        }
        final String[] providers = TranslateConfig.PROVIDERS;
        final CharSequence[] names = new CharSequence[providers.length];
        for (int i = 0; i < providers.length; i++) {
            names[i] = TranslateConfig.getProviderName(providers[i]);
        }
        final AlertDialog.Builder builder = new AlertDialog.Builder(context, getResourceProvider());
        builder.setTitle(getString(R.string.TranslationProvider));
        builder.setItems(names, (DialogInterface dialog, int which) -> {
            TranslateConfig.setProvider(providers[which]);
            refresh();
        });
        builder.setNegativeButton(getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showLanguageSelector(boolean target) {
        final Context context = getParentActivity();
        if (context == null) {
            return;
        }
        final List<String> codes = new ArrayList<>();
        final List<CharSequence> names = new ArrayList<>();
        if (target) {
            codes.add("app");
            names.add(getString(R.string.TranslatorTargetApp));
        } else {
            codes.add("auto");
            names.add(getString(R.string.TranslatorSourceAuto));
        }
        final FreeTranslator freeTranslator = FreeTranslatorRegistry.get();
        if (freeTranslator != null) {
            final List<String> languages = freeTranslator.getLanguages();
            if (languages != null) {
                for (String code : languages) {
                    if (TextUtils.isEmpty(code)) {
                        continue;
                    }
                    codes.add(code);
                    final Locale locale = Locale.forLanguageTag(code);
                    String name = locale.getDisplayName();
                    if (TextUtils.isEmpty(name)) {
                        name = code;
                    }
                    names.add(name + " - " + code);
                }
            }
        }
        final AlertDialog.Builder builder = new AlertDialog.Builder(context, getResourceProvider());
        builder.setTitle(getString(target ? R.string.TranslationTarget : R.string.TranslationSource));
        builder.setItems(names.toArray(new CharSequence[0]), (DialogInterface dialog, int which) -> {
            if (target) {
                TranslateConfig.setTargetLanguage(codes.get(which));
            } else {
                TranslateConfig.setSourceLanguage(codes.get(which));
            }
            refresh();
        });
        builder.setNegativeButton(getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void refresh() {
        if (listView != null && listView.adapter != null) {
            listView.adapter.update(true);
        }
    }
}
