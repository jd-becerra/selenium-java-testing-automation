package utils;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;

public class ClipboardUtil {
    public static String getClipboardText() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            return (String) clipboard.getData(DataFlavor.stringFlavor);
        } catch (Exception e) {
            Log.error("Could not retrieve clipboard content.");
            throw new RuntimeException("Failed to read clipboard contents", e);
        }
    }

    public static void clearClipboard() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            // Set clipboard content to an empty string
            StringSelection empty = new StringSelection("");
            clipboard.setContents(empty, null);
            Log.info("Clipboard cleared successfully.");
        } catch (Exception e) {
            Log.error("Failed to clear clipboard.");
            throw new RuntimeException("Failed to clear clipboard", e);
        }
    }
}
