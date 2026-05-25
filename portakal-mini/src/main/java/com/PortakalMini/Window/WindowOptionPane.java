package com.PortakalMini.Window;

public class WindowOptionPane {
    public static final int YES_OPTION = 0;
    public static final int NO_OPTION = 1;
    public static final int CANCEL_OPTION = 2;
    public static final int OK_OPTION = 0;
    public static final int CLOSED_OPTION = -1;

    public static final int YES_NO_OPTION = 0;
    public static final int YES_NO_CANCEL_OPTION = 1;
    public static final int OK_CANCEL_OPTION = 2;

    public static final int ERROR_MESSAGE = 0;
    public static final int INFORMATION_MESSAGE = 1;
    public static final int WARNING_MESSAGE = 2;
    public static final int QUESTION_MESSAGE = 3;
    public static final int PLAIN_MESSAGE = -1;

    public void showMessageDialog(String message) {
    }

    public void showMessageDialog(
        Object parent,
        String message,
        String title,
        int messageType
    ) {
    }

    public String showInputDialog(
        Object parent,
        String message,
        String title,
        int optionType
    ) {
        return null;
    }

    public int showConfirmDialog(
        Object parent,
        String message,
        String title,
        int optionType,
        int messageType
    ) {
        return 0;
    }
}
