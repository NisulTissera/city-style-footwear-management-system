package com.app.controllers;

import java.lang.reflect.Field;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import javax.swing.*;

public class UIUtils {
    
    /**
     * Retrieves a private component from a UI frame using Java Reflection.
     */
    public static <T> T getComponent(Object frame, String fieldName, Class<T> clazz) {
        try {
            Field field = frame.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return clazz.cast(field.get(frame));
        } catch (NoSuchFieldException | IllegalAccessException | ClassCastException e) {
            // Silently fail to avoid console noise if component not found
        }
        return null;
    }

    /**
     * Applies a uniform theme to a JFrame and all its children.
     */
    public static void applyTheme(JFrame frame) {
        if (frame == null) return;
        
        // Force background on content pane
        frame.getContentPane().setBackground(StyleConstants.BACKGROUND_COLOR);
        ((JComponent) frame.getContentPane()).setOpaque(true);
        
        // Apply recursively to all containers
        applyThemeRecursive(frame.getContentPane());
        
        // Final polish for the frame itself
        frame.repaint();
    }

    private static void applyThemeRecursive(Container container) {
        for (Component child : container.getComponents()) {
            styleComponent(child);
            if (child instanceof Container) {
                applyThemeRecursive((Container) child);
            }
        }
    }

    private static void styleComponent(Component component) {
        if (component instanceof JPanel) {
            component.setBackground(StyleConstants.BACKGROUND_COLOR);
            ((JPanel) component).setOpaque(true);
        } else if (component instanceof JButton) {
            JButton btn = (JButton) component;
            String text = btn.getText().toUpperCase();
            
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            
            if (text.contains("DELETE") || text.contains("CANCEL") || text.contains("LOGOUT")) {
                btn.setBackground(StyleConstants.DANGER_COLOR);
            } else if (text.contains("ADD") || text.contains("SAVE") || text.contains("CREATE") || text.contains("UPDATE") || text.contains("LOGIN")) {
                btn.setBackground(StyleConstants.SUCCESS_COLOR);
            } else {
                btn.setBackground(StyleConstants.PRIMARY_COLOR);
            }
            
            btn.setForeground(Color.WHITE);
            btn.setFont(StyleConstants.FONT_BUTTON);
            
            // Force basic UI to bypass Nimbus button painter
            btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
            
        } else if (component instanceof JLabel) {
            JLabel lbl = (JLabel) component;
            lbl.setForeground(StyleConstants.TEXT_PRIMARY);
            if (lbl.getFont().getSize() >= 20) {
                lbl.setFont(StyleConstants.FONT_HEADER);
                lbl.setForeground(StyleConstants.PRIMARY_COLOR); // Make the big title stand out
            } else {
                lbl.setFont(StyleConstants.FONT_BODY);
            }
        } else if (component instanceof JTextField || component instanceof JPasswordField) {
            JComponent textComp = (JComponent) component;
            textComp.setBackground(StyleConstants.SURFACE_COLOR);
            textComp.setForeground(StyleConstants.TEXT_PRIMARY);
            textComp.setFont(StyleConstants.FONT_BODY);
            textComp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(StyleConstants.SURFACE_COLOR.brighter(), 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
            if (component instanceof JTextField) {
                ((JTextField) component).setCaretColor(StyleConstants.TEXT_PRIMARY);
            } else {
                ((JPasswordField) component).setCaretColor(StyleConstants.TEXT_PRIMARY);
            }
        } else if (component instanceof JCheckBox) {
            JCheckBox cb = (JCheckBox) component;
            cb.setBackground(StyleConstants.BACKGROUND_COLOR);
            cb.setForeground(StyleConstants.TEXT_PRIMARY);
            cb.setOpaque(true);
        } else if (component instanceof JTable) {
            JTable table = (JTable) component;
            table.setBackground(StyleConstants.SURFACE_COLOR);
            table.setForeground(StyleConstants.TEXT_PRIMARY);
            table.setGridColor(StyleConstants.BACKGROUND_COLOR);
            table.setSelectionBackground(StyleConstants.PRIMARY_COLOR);
            table.setSelectionForeground(Color.WHITE);
            table.setRowHeight(25);
            
            table.getTableHeader().setBackground(StyleConstants.PRIMARY_COLOR);
            table.getTableHeader().setForeground(Color.WHITE);
            table.getTableHeader().setFont(StyleConstants.FONT_BUTTON);
            table.getTableHeader().setReorderingAllowed(false);
        } else if (component instanceof JScrollPane) {
            JScrollPane sp = (JScrollPane) component;
            sp.getViewport().setBackground(StyleConstants.BACKGROUND_COLOR);
            sp.setBorder(BorderFactory.createLineBorder(StyleConstants.SURFACE_COLOR));
            sp.setOpaque(false);
        }
    }
}
