package com.app.controllers;

import com.app.models.ShoeItem;
import com.app.screens.StockFrameCashier;
import com.app.services.ShoeService;

import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class StockCashierController {

    private final StockFrameCashier view;
    private final ShoeService shoeService;

    public StockCashierController(StockFrameCashier view) {
        this.view = view;
        this.shoeService = new ShoeService();
        initController();
    }

    private void initController() {
        loadData("");
        
        JButton btnSearch = UIUtils.getComponent(view, "btnSearch", JButton.class);
        if (btnSearch != null) {
            btnSearch.addActionListener(e -> {
                JTextField txtSearch = UIUtils.getComponent(view, "txtSearchItem", JTextField.class);
                if(txtSearch != null) {
                    loadData(txtSearch.getText().trim());
                }
            });
        }
    }

    private void loadData(String query) {
        JTable tblStock = UIUtils.getComponent(view, "tblStock", JTable.class);
        if (tblStock == null) return;

        DefaultTableModel model = (DefaultTableModel) tblStock.getModel();
        model.setRowCount(0);

        List<ShoeItem> items;
        if (query.isEmpty()) {
            items = shoeService.getAllShoes();
        } else {
            // searching by brand or model through ShoeService (simple brand search for now)
            items = shoeService.searchShoes(null, query, null, null, null);
        }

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
}
