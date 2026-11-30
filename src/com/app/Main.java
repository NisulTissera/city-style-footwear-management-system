package com.app;

import com.app.controllers.AppController;
import com.app.controllers.StyleConstants;
import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        // Set Look and Feel (Optional but good)
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
            // Set global defaults for the theme
            javax.swing.UIManager.put("control", StyleConstants.BACKGROUND_COLOR);
            javax.swing.UIManager.put("info", StyleConstants.BACKGROUND_COLOR);
            javax.swing.UIManager.put("nimbusBase", StyleConstants.BACKGROUND_COLOR);
            javax.swing.UIManager.put("nimbusAlertYellow", StyleConstants.SECONDARY_COLOR);
            javax.swing.UIManager.put("nimbusDisabledText", StyleConstants.TEXT_SECONDARY);
            javax.swing.UIManager.put("nimbusFocus", StyleConstants.PRIMARY_COLOR);
            javax.swing.UIManager.put("nimbusSelectedText", Color.WHITE);
            javax.swing.UIManager.put("nimbusSelectionBackground", StyleConstants.PRIMARY_COLOR);
            javax.swing.UIManager.put("text", StyleConstants.TEXT_PRIMARY);
            
            javax.swing.UIManager.put("Table.background", StyleConstants.SURFACE_COLOR);
            javax.swing.UIManager.put("Table.foreground", StyleConstants.TEXT_PRIMARY);
            javax.swing.UIManager.put("TableHeader.background", StyleConstants.PRIMARY_COLOR);
            javax.swing.UIManager.put("TableHeader.foreground", Color.WHITE);
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        // Initialize and start the application via Singleton
        java.awt.EventQueue.invokeLater(() -> {
            AppController.getInstance().start();
        });
    }
}
