package org.telegram.messenger;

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
}
