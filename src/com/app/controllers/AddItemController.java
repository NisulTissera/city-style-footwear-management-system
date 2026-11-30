package com.app.controllers;

import com.app.models.Category;
import com.app.models.ShoeItem;
import com.app.models.Supplier;
import com.app.screens.AddItemFrame;
import com.app.services.CategoryService;
import com.app.services.ShoeService;
import com.app.services.SupplierService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.util.List;

public class AddItemController {

    private final AddItemFrame view;
    private final CategoryService categoryService;
    private final SupplierService supplierService;
    private final ShoeService shoeService;

    public AddItemController(AddItemFrame view) {
        this.view = view;
        this.categoryService = new CategoryService();
        this.supplierService = new SupplierService();
        this.shoeService = new ShoeService();
        initController();
    }

    private void initController() {
        populateComboBoxes();

        JButton btnAdd = UIUtils.getComponent(view, "btnAdd", JButton.class);
        if (btnAdd != null) {
            for (java.awt.event.ActionListener al : btnAdd.getActionListeners()) {
                btnAdd.removeActionListener(al);
            }
            btnAdd.addActionListener(e -> addItem());
        }
    }

    private void populateComboBoxes() {
        JComboBox cmbCategory = UIUtils.getComponent(view, "cmbCategory", JComboBox.class);
        JComboBox cmbSupplier = UIUtils.getComponent(view, "cmbSupplier", JComboBox.class);

        if (cmbCategory != null) {
            cmbCategory.removeAllItems();
            List<Category> categories = categoryService.getAllCategories();
            for (Category c : categories) {
                // JComboBox stores Objects and calls toString()
                cmbCategory.addItem(c);
            }
        }

        if (cmbSupplier != null) {
            cmbSupplier.removeAllItems();
            List<Supplier> suppliers = supplierService.getAllSuppliers();
            for (Supplier s : suppliers) {
                cmbSupplier.addItem(s);
            }
        }
    }

    private void addItem() {
        JTextField txtModel = UIUtils.getComponent(view, "txtModel", JTextField.class);
        JTextField txtBrand = UIUtils.getComponent(view, "txtBrand", JTextField.class);
        JTextField txtSize = UIUtils.getComponent(view, "txtSize", JTextField.class);
        JTextField txtColor = UIUtils.getComponent(view, "txtColor", JTextField.class);
        JTextField txtPrice = UIUtils.getComponent(view, "txtPrice", JTextField.class);
        JTextField txtStock = UIUtils.getComponent(view, "txtStock", JTextField.class);
        JComboBox cmbCategory = UIUtils.getComponent(view, "cmbCategory", JComboBox.class);
        JComboBox cmbSupplier = UIUtils.getComponent(view, "cmbSupplier", JComboBox.class);

        if (txtModel == null || txtPrice == null) return; // fail safe

        try {
            String model = txtModel.getText().trim();
            String brand = txtBrand.getText().trim();
            String size = txtSize.getText().trim();
            String color = txtColor.getText().trim();
            
            if (model.isEmpty() || brand.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Model and Brand required", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double price = Double.parseDouble(txtPrice.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());

            if (price < 0 || stock < 0) {
                JOptionPane.showMessageDialog(view, "Price and Stock cannot be negative", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Category cat = (Category) cmbCategory.getSelectedItem();
            Supplier sup = (Supplier) cmbSupplier.getSelectedItem();

            if (cat == null || sup == null) {
                JOptionPane.showMessageDialog(view, "Please select Category and Supplier", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ShoeItem shoe = new ShoeItem(0, model, brand, cat.getId(), size, color, price, stock, sup.getId());
            boolean success = shoeService.addShoe(shoe);

            if (success) {
                JOptionPane.showMessageDialog(view, "Item added successfully!");
                view.dispose(); // close frame
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add item.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Invalid number format for Price or Stock", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
