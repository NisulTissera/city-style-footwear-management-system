package com.app.controllers;

import com.app.models.User;
import com.app.screens.LoginFrame;
import com.app.services.UserService;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginController {

    private final LoginFrame view;
    private final UserService userService;
    private final AppController appController;

    public LoginController(LoginFrame view, AppController appController) {
        this.view = view;
        this.appController = appController;
        this.userService = new UserService();
        initController();
    }

    private void initController() {
        JButton btnLogin = UIUtils.getComponent(view, "blogin", JButton.class);
        JCheckBox chkShowPassword = UIUtils.getComponent(view, "jcshow_password", JCheckBox.class);

        if (btnLogin != null) {
            // Remove existing listeners inserted by NetBeans GUI builder if any, though normally they just call empty methods
            for (java.awt.event.ActionListener al : btnLogin.getActionListeners()) {
                btnLogin.removeActionListener(al);
            }
            btnLogin.addActionListener(e -> login());
        }

        if (chkShowPassword != null) {
            chkShowPassword.addActionListener(e -> togglePasswordVisibility(chkShowPassword.isSelected()));
        }
    }

    private void togglePasswordVisibility(boolean isSelected) {
        JPasswordField txtPassword = UIUtils.getComponent(view, "jpassword", JPasswordField.class);
        if (txtPassword != null) {
            if (isSelected) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('*'); // default masking
            }
        }
    }

    private void login() {
        JTextField txtUser = UIUtils.getComponent(view, "jtuser", JTextField.class);
        JPasswordField txtPassword = UIUtils.getComponent(view, "jpassword", JPasswordField.class);

        if (txtUser == null || txtPassword == null) return;

        String username = txtUser.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Username and Password cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User user = userService.login(username, password);

        if (user != null) {
            appController.setCurrentUser(user);
            view.dispose(); // Close login frame
            appController.showMainFrame();
        } else {
            JOptionPane.showMessageDialog(view, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
