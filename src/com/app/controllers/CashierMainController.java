package com.app.controllers;

import com.app.screens.MainframeCashier;
import javax.swing.JButton;

public class CashierMainController {
    
    private final MainframeCashier view;
    private final AppController appController;

    public CashierMainController(MainframeCashier view, AppController appController) {
        this.view = view;
        this.appController = appController;
        initController();
    }

    private void initController() {
        JButton btnAddItem = UIUtils.getComponent(view, "btnAddItem", JButton.class);
        JButton btnLogout = UIUtils.getComponent(view, "btnLogout", JButton.class);
        JButton btnSearch = UIUtils.getComponent(view, "btnSearch", JButton.class);
        JButton btnStock = UIUtils.getComponent(view, "btnStock", JButton.class);
        JButton btnCategory = UIUtils.getComponent(view, "btnCategory", JButton.class);
        
        if(btnAddItem != null) clearAndAddListener(btnAddItem, e -> appController.openAddItemFrame());
        if(btnLogout != null) clearAndAddListener(btnLogout, e -> appController.logout(view));
        if(btnSearch != null) clearAndAddListener(btnSearch, e -> appController.openSearchFrame());
        if(btnStock != null) clearAndAddListener(btnStock, e -> appController.openStockCashier());
        if(btnCategory != null) clearAndAddListener(btnCategory, e -> appController.openCategoryFrame());
    }

    private void clearAndAddListener(JButton btn, java.awt.event.ActionListener al) {
        for (java.awt.event.ActionListener existing : btn.getActionListeners()) {
            btn.removeActionListener(existing);
        }
        btn.addActionListener(al);
    }
}
