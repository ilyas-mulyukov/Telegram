package org.telegram.messenger;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.telegram.tgnet.TLRPC;

public class DialogObjectTest {

    @Test
    public void folderRowIsNotAChatForAccessibilityFocus() {
        assertTrue(DialogObject.isFolderDialog(new TLRPC.TL_dialogFolder()));
    }

    @Test
    public void ordinaryDialogIsAChatForAccessibilityFocus() {
        assertFalse(DialogObject.isFolderDialog(new TLRPC.TL_dialog()));
    }
}
