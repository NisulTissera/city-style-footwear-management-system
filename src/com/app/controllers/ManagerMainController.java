package com.app.controllers;

import com.app.screens.MainframeManager;
import javax.swing.JButton;

public class ManagerMainController {
    
    private final MainframeManager view;
    private final AppController appController;

    public ManagerMainController(MainframeManager view, AppController appController) {
        this.view = view;
        this.appController = appController;
        initController();
    }

    private void initController() {
        JButton btnAddItem = UIUtils.getComponent(view, "btnAddItem", JButton.class);
        JButton btnLogout = UIUtils.getComponent(view, "btnLogout", JButton.class);
        JButton btnStockManagement = UIUtils.getComponent(view, "btnStockManagement", JButton.class);
        JButton btnCategory = UIUtils.getComponent(view, "btnCategory", JButton.class);
        JButton btnSuppliers = UIUtils.getComponent(view, "btnSuppliers", JButton.class);
        JButton btnAddCashier = UIUtils.getComponent(view, "btnAddCashier", JButton.class);
        JButton btnApprovals = UIUtils.getComponent(view, "btnApprovals", JButton.class);
        JButton btnDiscount = UIUtils.getComponent(view, "btnDiscount", JButton.class);
        JButton btnThresholds = UIUtils.getComponent(view, "btnThresholds", JButton.class);
        
        // Setup existing buttons
        if(btnAddItem != null) clearAndAddListener(btnAddItem, e -> appController.openAddItemFrame());
        if(btnLogout != null) clearAndAddListener(btnLogout, e -> appController.logout(view));
        if(btnStockManagement != null) clearAndAddListener(btnStockManagement, e -> appController.openStockManager());
        if(btnCategory != null) clearAndAddListener(btnCategory, e -> appController.openCategoryFrame());
        if(btnSuppliers != null) clearAndAddListener(btnSuppliers, e -> appController.openSupplierFrame());
        if(btnAddCashier != null) clearAndAddListener(btnAddCashier, e -> appController.openAddCashierFrame());
        if(btnApprovals != null) clearAndAddListener(btnApprovals, e -> appController.openApprovalsFrame());
        if(btnDiscount != null) clearAndAddListener(btnDiscount, e -> appController.openOverrideDiscountsFrame());
        if(btnThresholds != null) clearAndAddListener(btnThresholds, e -> appController.openThresholdsFrame());
    }
    
    private void clearAndAddListener(JButton btn, java.awt.event.ActionListener al) {
        for (java.awt.event.ActionListener existing : btn.getActionListeners()) {
            btn.removeActionListener(existing);
        }
        btn.addActionListener(al);
    }
}
