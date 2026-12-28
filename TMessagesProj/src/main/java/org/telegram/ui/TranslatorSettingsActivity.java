package org.telegram.ui;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;

import org.telegram.messenger.R;
import org.telegram.messenger.TranslateConfig;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

/** Settings for the free translation providers used by users without Telegram Premium. */
public class TranslatorSettingsActivity extends UniversalFragment {

    private static final int ID_PROVIDER = 1;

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
        items.add(UItem.asShadow(getString(R.string.TranslationProviderInfo)));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_PROVIDER) {
            showProviderSelector();
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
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
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNegativeButton(getString(R.string.Cancel), null);
        showDialog(builder.create());
    }
}
