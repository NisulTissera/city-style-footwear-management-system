package com.app.controllers;

import com.app.models.ShoeItem;
import com.app.screens.StockFrameManager;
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

public class StockManagerController {

    private final StockFrameManager view;
    private final ShoeService shoeService;
    private final StockService stockService;

    public StockManagerController(StockFrameManager view) {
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
        JButton btnUpdate = UIUtils.getComponent(view, "btnUpdate", JButton.class);
        JButton btnClear = UIUtils.getComponent(view, "btnClear", JButton.class);
        JTable tblStock = UIUtils.getComponent(view, "tblStock", JTable.class);

        if (btnSearch != null) {
            btnSearch.addActionListener(e -> {
                JTextField txtSearch = UIUtils.getComponent(view, "txtSearch", JTextField.class);
                loadData(txtSearch != null ? txtSearch.getText().trim() : "");
            });
        }

        if (btnUpdate != null) {
            btnUpdate.addActionListener(e -> updateStock());
        }

        if (btnClear != null) {
            btnClear.addActionListener(e -> clearFields());
        }

        if (tblStock != null) {
            tblStock.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int row = tblStock.getSelectedRow();
                    if (row >= 0) {
                        setFormFields(
                            tblStock.getValueAt(row, 0).toString(),
                            tblStock.getValueAt(row, 4).toString()
                        );
                    }
                }
            });
        }
    }

    private void loadData(String query) {
        JTable tblStock = UIUtils.getComponent(view, "tblStock", JTable.class);
        if (tblStock == null) return;

        DefaultTableModel model = (DefaultTableModel) tblStock.getModel();
        model.setRowCount(0);

        List<ShoeItem> items = query.isEmpty() ? shoeService.getAllShoes() : shoeService.searchShoes(null, query, null, null, null);

        for (ShoeItem item : items) {
            model.addRow(new Object[]{
                item.getId(),
                item.getModel(),
                item.getBrand(),
                item.getSize(),
                item.getStock()
            });
        }
    }

    private void setFormFields(String id, String stock) {
        JTextField txtId = UIUtils.getComponent(view, "txtItemId", JTextField.class);
        JTextField txtCurrent = UIUtils.getComponent(view, "txtCurrentStock", JTextField.class);
        
        if (txtId != null) {
            txtId.setText(id);
            txtId.setEditable(false);
        }
        if (txtCurrent != null) {
            txtCurrent.setText(stock);
            txtCurrent.setEditable(false);
        }
    }

    private void clearFields() {
        JTextField txtId = UIUtils.getComponent(view, "txtItemId", JTextField.class);
        JTextField txtCurrent = UIUtils.getComponent(view, "txtCurrentStock", JTextField.class);
        JTextField txtAdd = UIUtils.getComponent(view, "txtAddStock", JTextField.class);
        JTextField txtReduce = UIUtils.getComponent(view, "txtReduceStock", JTextField.class);

        if (txtId != null) { txtId.setText(""); txtId.setEditable(true); }
        if (txtCurrent != null) txtCurrent.setText("");
        if (txtAdd != null) txtAdd.setText("");
        if (txtReduce != null) txtReduce.setText("");
    }

    private void updateStock() {
        JTextField txtId = UIUtils.getComponent(view, "txtItemId", JTextField.class);
        JTextField txtAdd = UIUtils.getComponent(view, "txtAddStock", JTextField.class);
        JTextField txtReduce = UIUtils.getComponent(view, "txtReduceStock", JTextField.class);

        if (txtId == null || txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Select an item to update", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int shoeId = Integer.parseInt(txtId.getText().trim());
            int add = txtAdd != null && !txtAdd.getText().isEmpty() ? Integer.parseInt(txtAdd.getText().trim()) : 0;
            int reduce = txtReduce != null && !txtReduce.getText().isEmpty() ? Integer.parseInt(txtReduce.getText().trim()) : 0;

            int netChange = add - reduce;
            if (netChange == 0) {
                JOptionPane.showMessageDialog(view, "No meaningful change specified", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            boolean success = stockService.updateStock(shoeId, netChange);
            if (success) {
                JOptionPane.showMessageDialog(view, "Stock updated successfully!");
                loadData("");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to update stock", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Invalid numerical inputs", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
