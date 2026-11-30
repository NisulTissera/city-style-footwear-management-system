package com.app.controllers;

import com.app.models.Supplier;
import com.app.screens.SupplierFrame;
import com.app.screens.AddSupplierFrame;
import com.app.screens.UpdateSupplier;
import com.app.screens.DeleteSupplier;
import com.app.services.SupplierService;

import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class SupplierController {

    private final SupplierFrame view;
    private final SupplierService supplierService;

    public SupplierController(SupplierFrame view) {
        this.view = view;
        this.supplierService = new SupplierService();
        initController();
    }

    private void initController() {
        loadData();

        JButton btnAdd = UIUtils.getComponent(view, "btnAdd", JButton.class);
        JButton btnUpdate = UIUtils.getComponent(view, "btnUpdate", JButton.class);
        JButton btnDelete = UIUtils.getComponent(view, "btnDelete", JButton.class);
        JButton btnRefresh = UIUtils.getComponent(view, "btnRefresh", JButton.class);
        JButton btnBack = UIUtils.getComponent(view, "btnBack", JButton.class);

        if (btnAdd != null) btnAdd.addActionListener(e -> openAddSupplier());
        if (btnUpdate != null) btnUpdate.addActionListener(e -> openUpdateSupplier());
        if (btnDelete != null) btnDelete.addActionListener(e -> openDeleteSupplier());
        if (btnRefresh != null) btnRefresh.addActionListener(e -> loadData());
        if (btnBack != null) btnBack.addActionListener(e -> view.dispose());
    }

    private void loadData() {
        JTable tblSupplierManagement = UIUtils.getComponent(view, "tblSupplierManagement", JTable.class);
        if (tblSupplierManagement == null) return;

        DefaultTableModel model = (DefaultTableModel) tblSupplierManagement.getModel();
        model.setRowCount(0);

        List<Supplier> suppliers = supplierService.getAllSuppliers();
        for (Supplier s : suppliers) {
            model.addRow(new Object[]{
                s.getId(),
                s.getName(),
                s.getPhone(),
                s.getEmail(),
                s.getAddress()
            });
        }
    }

    private void openAddSupplier() {
        AddSupplierFrame frame = new AddSupplierFrame();
        new AddSupplierController(frame);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    private void openUpdateSupplier() {
        JTable tbl = UIUtils.getComponent(view, "tblSupplierManagement", JTable.class);
        if (tbl == null || tbl.getSelectedRow() < 0) {
            javax.swing.JOptionPane.showMessageDialog(view, "Please select a supplier to update.");
            return;
        }

        int row = tbl.getSelectedRow();
        int id = Integer.parseInt(tbl.getValueAt(row, 0).toString());
        String name = tbl.getValueAt(row, 1).toString();
        String phone = tbl.getValueAt(row, 2).toString();
        String email = tbl.getValueAt(row, 3).toString();
        String address = tbl.getValueAt(row, 4).toString();
        
        Supplier selected = new Supplier(id, name, phone, email, address);

        UpdateSupplier frame = new UpdateSupplier();
        new UpdateSupplierController(frame, selected, this);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    private void openDeleteSupplier() {
        JTable tbl = UIUtils.getComponent(view, "tblSupplierManagement", JTable.class);
        if (tbl == null || tbl.getSelectedRow() < 0) {
            javax.swing.JOptionPane.showMessageDialog(view, "Please select a supplier to delete.");
            return;
        }

        int row = tbl.getSelectedRow();
        int id = Integer.parseInt(tbl.getValueAt(row, 0).toString());
        String name = tbl.getValueAt(row, 1).toString();
        String phone = tbl.getValueAt(row, 2).toString();
        String email = tbl.getValueAt(row, 3).toString();
        String address = tbl.getValueAt(row, 4).toString();
        
        Supplier selected = new Supplier(id, name, phone, email, address);

        DeleteSupplier frame = new DeleteSupplier();
        new DeleteSupplierController(frame, selected, this);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
    
    public void refreshTable() {
        loadData();
    }
}
