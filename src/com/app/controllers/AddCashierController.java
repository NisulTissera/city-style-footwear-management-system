package com.app.controllers;

import com.app.screens.AddCashierFrame;
import com.app.services.UserService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddCashierController {

    private final AddCashierFrame view;
    private final UserService userService;

    public AddCashierController(AddCashierFrame view) {
        this.view = view;
        this.userService = new UserService();
        initController();
    }

    private void initController() {
        JButton btnCreate = UIUtils.getComponent(view, "btnCreate", JButton.class);
        if (btnCreate != null) {
            btnCreate.addActionListener(e -> addCashier());
        }
    }

    private void addCashier() {
        JTextField txtUsername = UIUtils.getComponent(view, "txtUsername", JTextField.class);
        JTextField txtPassword = UIUtils.getComponent(view, "txtPassword", JTextField.class);
        // Note: txtName and txtPhone are present in UI but User schema only tracks username, password, role.
        
        if (txtUsername == null || txtPassword == null) return;

        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Username and Password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success = userService.addCashier(username, password);
        if (success) {
            JOptionPane.showMessageDialog(view, "Cashier account created successfully!");
            view.dispose();
        } else {
            JOptionPane.showMessageDialog(view, "Failed to create cashier. Username may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
