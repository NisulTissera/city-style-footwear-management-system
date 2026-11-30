package com.app.controllers;

import com.app.models.ShoeItem;
import com.app.screens.OverrideDiscounts;
import com.app.services.ShoeService;
import com.app.services.StockService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class OverrideDiscountsController {

    private final OverrideDiscounts view;
    private final ShoeService shoeService;
    private final StockService stockService;

    public OverrideDiscountsController(OverrideDiscounts view) {
        this.view = view;
        this.shoeService = new ShoeService();
        this.stockService = new StockService();
        initController();
    }

    private void initController() {
        loadData("");
        setupListeners();
    }

    private void setupListeners() {
        JButton btnSearch = UIUtils.getComponent(view, "btnSearch", JButton.class);
        JButton btnApply = UIUtils.getComponent(view, "btnApply", JButton.class);
        JButton btnClear = UIUtils.getComponent(view, "btnClear", JButton.class);
        JTable tblItems = UIUtils.getComponent(view, "tblItems", JTable.class);

        if (btnSearch != null) {
            btnSearch.addActionListener(e -> {
                JTextField txtSearch = UIUtils.getComponent(view, "txtSearch", JTextField.class);
                loadData(txtSearch != null ? txtSearch.getText().trim() : "");
            });
        }

        if (btnApply != null) btnApply.addActionListener(e -> applyDiscount());
        if (btnClear != null) btnClear.addActionListener(e -> clearFields());

        if (tblItems != null) {
            tblItems.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int row = tblItems.getSelectedRow();
                    if (row >= 0) {
                        setFormFields(
                            tblItems.getValueAt(row, 0).toString(),
                            tblItems.getValueAt(row, 1).toString(),
                            tblItems.getValueAt(row, 4).toString()
                        );
                    }
                }
            });
            
            // Add listener to Calculate new price automatically when discount changes
            JTextField txtDiscount = UIUtils.getComponent(view, "txtDiscount", JTextField.class);
            if (txtDiscount != null) {
                txtDiscount.addKeyListener(new java.awt.event.KeyAdapter() {
                    public void keyReleased(java.awt.event.KeyEvent evt) {
                        calculateNewPrice();
                    }
                });
            }
        }
    }

    private void loadData(String query) {
        JTable tblItems = UIUtils.getComponent(view, "tblItems", JTable.class);
        if (tblItems == null) return;

        DefaultTableModel model = (DefaultTableModel) tblItems.getModel();
        model.setRowCount(0);

        List<ShoeItem> items = query.isEmpty() ? shoeService.getAllShoes() : shoeService.searchShoes(null, query, null, null, null);

        for (ShoeItem item : items) {
            model.addRow(new Object[]{
                item.getId(),
                item.getModel(),
                item.getBrand(),
                item.getCategoryId(),
                item.getPrice(),
                item.getStock()
            });
        }
    }

    private void setFormFields(String id, String model, String originalPrice) {
        JTextField txtId = UIUtils.getComponent(view, "txtItemId", JTextField.class);
        JTextField txtModel = UIUtils.getComponent(view, "txtModel", JTextField.class);
        JTextField txtOriginalPrize = UIUtils.getComponent(view, "txtOriginalPrize", JTextField.class);

        if (txtId != null) { txtId.setText(id); txtId.setEditable(false); }
        if (txtModel != null) { txtModel.setText(model); txtModel.setEditable(false); }
        if (txtOriginalPrize != null) { txtOriginalPrize.setText(originalPrice); txtOriginalPrize.setEditable(false); }
    }

    private void calculateNewPrice() {
        JTextField txtOriginalPrize = UIUtils.getComponent(view, "txtOriginalPrize", JTextField.class);
        JTextField txtDiscount = UIUtils.getComponent(view, "txtDiscount", JTextField.class);
        JTextField txtNewPrize = UIUtils.getComponent(view, "txtNewPrize", JTextField.class);

        if (txtOriginalPrize == null || txtDiscount == null || txtNewPrize == null) return;
        if (txtOriginalPrize.getText().isEmpty() || txtDiscount.getText().isEmpty()) return;

        try {
            double original = Double.parseDouble(txtOriginalPrize.getText().trim());
            double discountPercent = Double.parseDouble(txtDiscount.getText().trim());
            double newPrice = original - (original * (discountPercent / 100.0));
            txtNewPrize.setText(String.format("%.2f", newPrice));
            txtNewPrize.setEditable(false);
        } catch (NumberFormatException ignored) {}
    }

    private void clearFields() {
        JTextField txtId = UIUtils.getComponent(view, "txtItemId", JTextField.class);
        JTextField txtModel = UIUtils.getComponent(view, "txtModel", JTextField.class);
        JTextField txtOriginalPrize = UIUtils.getComponent(view, "txtOriginalPrize", JTextField.class);
        JTextField txtDiscount = UIUtils.getComponent(view, "txtDiscount", JTextField.class);
        JTextField txtNewPrize = UIUtils.getComponent(view, "txtNewPrize", JTextField.class);

        if (txtId != null) { txtId.setText(""); txtId.setEditable(true); }
        if (txtModel != null) { txtModel.setText(""); txtModel.setEditable(true); }
        if (txtOriginalPrize != null) { txtOriginalPrize.setText(""); txtOriginalPrize.setEditable(true); }
        if (txtDiscount != null) txtDiscount.setText("");
        if (txtNewPrize != null) txtNewPrize.setText("");
    }

    private void applyDiscount() {
        JTextField txtDiscount = UIUtils.getComponent(view, "txtDiscount", JTextField.class);
        if (txtDiscount == null || txtDiscount.getText().isEmpty()) return;

        try {
            double discount = Double.parseDouble(txtDiscount.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(view, "Apply " + discount + "% discount to all items?", "Confirm Override", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = stockService.applyDiscountToAll(discount);
                if (success) {
                    JOptionPane.showMessageDialog(view, "Discount applied successfully to all items!");
                    loadData("");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(view, "Failed to apply discount.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Invalid discount percentage", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
