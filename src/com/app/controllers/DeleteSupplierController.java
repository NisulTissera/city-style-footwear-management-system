package com.app.controllers;

import com.app.models.Supplier;
import com.app.screens.DeleteSupplier;
import com.app.services.SupplierService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class DeleteSupplierController {

    private final DeleteSupplier view;
    private final SupplierService supplierService;
    private final Supplier selectedSupplier;
    private final SupplierController parentNode;

    public DeleteSupplierController(DeleteSupplier view, Supplier selectedSupplier, SupplierController parentNode) {
        this.view = view;
        this.selectedSupplier = selectedSupplier;
        this.parentNode = parentNode;
        this.supplierService = new SupplierService();
        initController();
    }

    private void initController() {
        populateData();

        JButton btnDelete = UIUtils.getComponent(view, "btnDelete", JButton.class);
        if (btnDelete != null) {
            btnDelete.addActionListener(e -> deleteSupplier());
        }
    }

    private void populateData() {
        JTextField txt1 = UIUtils.getComponent(view, "jTextField1", JTextField.class);
        JTextField txt2 = UIUtils.getComponent(view, "jTextField2", JTextField.class);
        JTextField txt3 = UIUtils.getComponent(view, "jTextField3", JTextField.class);
        JTextField txt4 = UIUtils.getComponent(view, "jTextField4", JTextField.class);

        if (txt1 != null) { txt1.setText(selectedSupplier.getName()); txt1.setEditable(false); }
        if (txt2 != null) { txt2.setText(selectedSupplier.getPhone()); txt2.setEditable(false); }
        if (txt3 != null) { txt3.setText(selectedSupplier.getEmail()); txt3.setEditable(false); }
        if (txt4 != null) { txt4.setText(selectedSupplier.getAddress()); txt4.setEditable(false); }
    }

    private void deleteSupplier() {
        int confirm = JOptionPane.showConfirmDialog(view, "Are you sure you want to delete supplier: " + selectedSupplier.getName() + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = supplierService.deleteSupplier(selectedSupplier.getId());
            if (success) {
                JOptionPane.showMessageDialog(view, "Supplier deleted successfully!");
                parentNode.refreshTable();
                view.dispose();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to delete supplier.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
