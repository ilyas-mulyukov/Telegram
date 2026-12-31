package org.telegram.messenger;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.telegram.tgnet.TLRPC;

public class DialogObjectTest {

    @Test
    public void folderRowIsNotAChatForAccessibilityFocus() {
        assertFalse(DialogObject.isChatForAccessibilityFocus(new TLRPC.TL_dialogFolder()));
    }

    @Test
    public void ordinaryDialogIsAChatForAccessibilityFocus() {
        assertTrue(DialogObject.isChatForAccessibilityFocus(new TLRPC.TL_dialog()));
    }

    @Test
    public void communityChatAndUserRowsAreChatsForAccessibilityFocus() {
        assertTrue(DialogObject.isChatForAccessibilityFocus(new TLRPC.TL_chat()));
        assertTrue(DialogObject.isChatForAccessibilityFocus(new TLRPC.TL_user()));
    }

    @Test
    public void emptyItemIsNotAChatForAccessibilityFocus() {
        assertFalse(DialogObject.isChatForAccessibilityFocus(null));
    }

    @Test
    public void defaultFolderUsesTheAllChatsName() {
        MessagesController.DialogFilter filter = new MessagesController.DialogFilter();
        filter.id = 0;
        filter.name = "ignored";
        assertEquals("Все чаты", DialogObject.getFilterTitle(filter, "Все чаты"));
    }

    @Test
    public void customFolderUsesItsOwnName() {
        MessagesController.DialogFilter filter = new MessagesController.DialogFilter();
        filter.id = 7;
        filter.name = "Новые";
        assertEquals("Новые", DialogObject.getFilterTitle(filter, "Все чаты"));
    }
}
