package com.app.controllers;

import com.app.models.Supplier;
import com.app.screens.AddSupplierFrame;
import com.app.services.SupplierService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddSupplierController {

    private final AddSupplierFrame view;
    private final SupplierService supplierService;

    public AddSupplierController(AddSupplierFrame view) {
        this.view = view;
        this.supplierService = new SupplierService();
        initController();
    }

    private void initController() {
        JButton btnSave = UIUtils.getComponent(view, "btnSave", JButton.class);
        if (btnSave != null) {
            btnSave.addActionListener(e -> saveSupplier());
        }
    }

    private void saveSupplier() {
        JTextField txtName = UIUtils.getComponent(view, "txtSupplierName", JTextField.class);
        JTextField txtPhone = UIUtils.getComponent(view, "txtPhone", JTextField.class);
        JTextField txtEmail = UIUtils.getComponent(view, "txtEmail", JTextField.class);
        JTextField txtAddress = UIUtils.getComponent(view, "txtAddress", JTextField.class);

        if (txtName == null || txtPhone == null || txtEmail == null || txtAddress == null) return;

        String name = txtName.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String address = txtAddress.getText().trim();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(view, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Supplier newSupplier = new Supplier(0, name, phone, email, address);
        boolean success = supplierService.addSupplier(newSupplier);
        if (success) {
            JOptionPane.showMessageDialog(view, "Supplier added successfully!");
            view.dispose();
        } else {
            JOptionPane.showMessageDialog(view, "Failed to add supplier.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
