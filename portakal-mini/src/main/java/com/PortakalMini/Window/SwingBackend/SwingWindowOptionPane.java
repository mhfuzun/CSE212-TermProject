package com.PortakalMini.Window.SwingBackend;

import javax.swing.JOptionPane;
import java.awt.Component;

import com.PortakalMini.Window.WindowOptionPane;

public class SwingWindowOptionPane extends WindowOptionPane {
    @Override
    public void showMessageDialog(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    @Override
    public void showMessageDialog(
        Object parent,
        String message,
        String title,
        int messageType
    ) {
        Component parentComponent = parent instanceof Component ? (Component)parent : null;
        JOptionPane.showMessageDialog(
            parentComponent,
            message,
            title,
            messageType
        );
    }

    @Override
    public String showInputDialog(
        Object parent,
        String message,
        String title,
        int optionType
    ) {
        Component parentComponent = parent instanceof Component ? (Component)parent : null;
        return JOptionPane.showInputDialog(
            parentComponent,
            message,
            title,
            optionType
        );
    }

    @Override
    public int showConfirmDialog(
        Object parent,
        String message,
        String title,
        int optionType,
        int messageType
    ) {
        Component parentComponent = parent instanceof Component ? (Component)parent : null;
        return JOptionPane.showConfirmDialog(
            parentComponent,
            message,
            title,
            optionType,
            messageType
        );
    }
}
