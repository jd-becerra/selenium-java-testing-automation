package utils;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;

/**
 * Utility class for interacting with the system clipboard.
 *
 * Provides methods for reading and clearing clipboard content.
 */
public class ClipboardUtil {

    /**
     * Retrieves the current text content of the system clipboard.
     *
     * @return Text from the system clipboard
     * @throws RuntimeException if the clipboard cannot be read
     */
    public static String getClipboardText() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            return (String) clipboard.getData(DataFlavor.stringFlavor);
        } catch (Exception e) {
            Log.error("Could not retrieve clipboard content.");
            throw new RuntimeException("Failed to read clipboard contents", e);
        }
    }

    /**
     * Clears the system clipboard by setting its content to an empty string.
     *
     * @throws RuntimeException if the clipboard cannot be cleared
     */
    public static void clearClipboard() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            StringSelection empty = new StringSelection("");
            clipboard.setContents(empty, null);
            Log.info("Clipboard cleared successfully.");
        } catch (Exception e) {
            Log.error("Failed to clear clipboard.");
            throw new RuntimeException("Failed to clear clipboard", e);
        }
    }
}
