package org.telegram.ui;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.AccessibilityConfig;
import org.telegram.messenger.R;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

/** Accessibility options added by this fork. */
public class AccessibilitySettingsActivity extends UniversalFragment {

    private static final int ID_SHOW_CHAT_TYPE = 1;
    private static final int ID_SHOW_PINNED_CHATS = 2;
    private static final int ID_SHOW_MUTED_CHATS = 3;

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
        return getString(R.string.AccessibilitySettings);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader(getString(R.string.AccessibilitySettings)));
        items.add(UItem.asCheck(ID_SHOW_CHAT_TYPE, getString(R.string.ShowChatType)).setChecked(AccessibilityConfig.isShowChatType()));
        items.add(UItem.asCheck(ID_SHOW_PINNED_CHATS, getString(R.string.ShowPinnedChats)).setChecked(AccessibilityConfig.isShowPinnedChats()));
        items.add(UItem.asCheck(ID_SHOW_MUTED_CHATS, getString(R.string.ShowMutedChats)).setChecked(AccessibilityConfig.isShowMutedChats()));
        items.add(UItem.asShadow(getString(R.string.ShowChatTypeInfo)));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_SHOW_CHAT_TYPE) {
            AccessibilityConfig.toggleShowChatType();
            listView.adapter.update(true);
        } else if (item.id == ID_SHOW_PINNED_CHATS) {
            AccessibilityConfig.toggleShowPinnedChats();
            listView.adapter.update(true);
        } else if (item.id == ID_SHOW_MUTED_CHATS) {
            AccessibilityConfig.toggleShowMutedChats();
            listView.adapter.update(true);
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}
