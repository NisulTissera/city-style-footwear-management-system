package com.app.controllers;

import com.app.models.ShoeItem;
import com.app.screens.ThresholdsFrame;
import com.app.services.ShoeService;
import com.app.services.StockService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.util.List;

public class ThresholdsController {

    private final ThresholdsFrame view;
    private final ShoeService shoeService;
    private final StockService stockService;

    // We will hold the items to map the combo box selection to shoe ID
    private List<ShoeItem> items;

    public ThresholdsController(ThresholdsFrame view) {
        this.view = view;
        this.shoeService = new ShoeService();
        this.stockService = new StockService();
        initController();
    }

    private void initController() {
        populateShoes();

        JButton btnSave = UIUtils.getComponent(view, "btnSave", JButton.class);
        if (btnSave != null) {
            btnSave.addActionListener(e -> saveThreshold());
        }
    }

    private void populateShoes() {
        JComboBox cmbCategory = UIUtils.getComponent(view, "cmbCategory", JComboBox.class);
        if (cmbCategory == null) return;

        cmbCategory.removeAllItems();
        items = shoeService.getAllShoes();
        for (ShoeItem item : items) {
            cmbCategory.addItem(item.getModel() + " - " + item.getBrand());
        }
    }

    private void saveThreshold() {
        JComboBox cmbCategory = UIUtils.getComponent(view, "cmbCategory", JComboBox.class);
        JTextField txtStockLevel = UIUtils.getComponent(view, "txtStockLevel", JTextField.class);

        if (cmbCategory == null || txtStockLevel == null) return;

        int selectedIdx = cmbCategory.getSelectedIndex();
        if (selectedIdx < 0 || selectedIdx >= items.size()) {
            JOptionPane.showMessageDialog(view, "Please select an item.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int minStock = Integer.parseInt(txtStockLevel.getText().trim());
            if (minStock < 0) {
                JOptionPane.showMessageDialog(view, "Threshold cannot be negative.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int shoeId = items.get(selectedIdx).getId();
            boolean success = stockService.setThreshold(shoeId, minStock);

            if (success) {
                JOptionPane.showMessageDialog(view, "Threshold updated successfully!");
                view.dispose();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to update threshold.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Invalid stock level format.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
