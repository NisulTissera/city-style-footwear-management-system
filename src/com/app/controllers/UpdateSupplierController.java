package com.app.controllers;

import com.app.models.Supplier;
import com.app.screens.UpdateSupplier;
import com.app.services.SupplierService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class UpdateSupplierController {

    private final UpdateSupplier view;
    private final SupplierService supplierService;
    private final Supplier selectedSupplier;
    private final SupplierController parentNode;

    public UpdateSupplierController(UpdateSupplier view, Supplier selectedSupplier, SupplierController parentNode) {
        this.view = view;
        this.selectedSupplier = selectedSupplier;
        this.parentNode = parentNode;
        this.supplierService = new SupplierService();
        initController();
    }

    private void initController() {
        populateData();

        JButton btnUpdate = UIUtils.getComponent(view, "btnUpdate", JButton.class);
        if (btnUpdate != null) {
            btnUpdate.addActionListener(e -> updateSupplier());
        }
    }

    private void populateData() {
        JTextField txt1 = UIUtils.getComponent(view, "jTextField1", JTextField.class);
        JTextField txt2 = UIUtils.getComponent(view, "jTextField2", JTextField.class);
        JTextField txt3 = UIUtils.getComponent(view, "jTextField3", JTextField.class);
        JTextField txt4 = UIUtils.getComponent(view, "jTextField4", JTextField.class);

        if (txt1 != null) txt1.setText(selectedSupplier.getName());
        if (txt2 != null) txt2.setText(selectedSupplier.getPhone());
        if (txt3 != null) txt3.setText(selectedSupplier.getEmail());
        if (txt4 != null) txt4.setText(selectedSupplier.getAddress());
    }

    private void updateSupplier() {
        JTextField txt1 = UIUtils.getComponent(view, "jTextField1", JTextField.class);
        JTextField txt2 = UIUtils.getComponent(view, "jTextField2", JTextField.class);
        JTextField txt3 = UIUtils.getComponent(view, "jTextField3", JTextField.class);
        JTextField txt4 = UIUtils.getComponent(view, "jTextField4", JTextField.class);

        if (txt1 == null || txt2 == null || txt3 == null || txt4 == null) return;

        String name = txt1.getText().trim();
        String phone = txt2.getText().trim();
        String email = txt3.getText().trim();
        String address = txt4.getText().trim();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(view, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Supplier updated = new Supplier(selectedSupplier.getId(), name, phone, email, address);
        boolean success = supplierService.updateSupplier(updated);
        if (success) {
            JOptionPane.showMessageDialog(view, "Supplier updated successfully!");
            parentNode.refreshTable();
            view.dispose();
        } else {
            JOptionPane.showMessageDialog(view, "Failed to update supplier.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
