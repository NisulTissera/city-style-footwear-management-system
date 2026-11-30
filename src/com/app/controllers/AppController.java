package com.app.controllers;

import com.app.models.User;
import com.app.screens.*;

public class AppController {
    
    private static AppController instance;
    private User currentUser;
    private LoginFrame loginFrame;
    private MainframeManager managerFrame;
    private MainframeCashier cashierFrame;
    
    public static AppController getInstance() {
        if (instance == null) {
            instance = new AppController();
        }
        return instance;
    }
    
    public void start() {
        loginFrame = new LoginFrame();
        new LoginController(loginFrame, this);
        UIUtils.applyTheme(loginFrame);
        loginFrame.setVisible(true);
    }
    
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public void showMainFrame() {
        if (currentUser == null) {
            currentUser = com.app.Session.currentUser;
        }
        if (currentUser == null) return;
        
        if ("manager".equalsIgnoreCase(currentUser.getRole())) {
            managerFrame = new MainframeManager();
            new ManagerMainController(managerFrame, this);
            UIUtils.applyTheme(managerFrame);
            managerFrame.setVisible(true);
        } else {
            cashierFrame = new MainframeCashier();
            new CashierMainController(cashierFrame, this);
            UIUtils.applyTheme(cashierFrame);
            cashierFrame.setVisible(true);
        }
    }
    
    public void logout(javax.swing.JFrame currentFrame) {
        currentFrame.dispose();
        this.currentUser = null;
        start();
    }
    
    // Window navigation methods for specific features
    public void openAddItemFrame() {
        AddItemFrame frame = new AddItemFrame();
        new AddItemController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
    
    public void openSearchFrame() {
        SearchPopFrame frame = new SearchPopFrame();
        new SearchController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openStockCashier() {
        StockFrameCashier frame = new StockFrameCashier();
        new StockCashierController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openStockManager() {
        StockFrameManager frame = new StockFrameManager();
        new StockManagerController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openCategoryFrame() {
        AddCategoryFrame frame = new AddCategoryFrame();
        new AddCategoryController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openSupplierFrame() {
        SupplierFrame frame = new SupplierFrame();
        new SupplierController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openAddCashierFrame() {
        AddCashierFrame frame = new AddCashierFrame();
        new AddCashierController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openApprovalsFrame() {
        ApprovalsFrame frame = new ApprovalsFrame();
        new ApprovalsController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openOverrideDiscountsFrame() {
        OverrideDiscounts frame = new OverrideDiscounts();
        new OverrideDiscountsController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public void openThresholdsFrame() {
        ThresholdsFrame frame = new ThresholdsFrame();
        new ThresholdsController(frame);
        UIUtils.applyTheme(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
