package com.app.controllers;

import com.app.models.Category;
import com.app.screens.AddCategoryFrame;
import com.app.services.CategoryService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AddCategoryController {

    private final AddCategoryFrame view;
    private final CategoryService categoryService;

    public AddCategoryController(AddCategoryFrame view) {
        this.view = view;
        this.categoryService = new CategoryService();
        initController();
    }

    private void initController() {
        loadData();

        JButton btnAdd = UIUtils.getComponent(view, "btnAdd", JButton.class);
        if (btnAdd != null) {
            btnAdd.addActionListener(e -> addCategory());
        }
    }

    private void loadData() {
        JTable tblCategory = UIUtils.getComponent(view, "tblCategory", JTable.class);
        if (tblCategory == null) return;

        DefaultTableModel model = (DefaultTableModel) tblCategory.getModel();
        model.setRowCount(0);

        List<Category> categories = categoryService.getAllCategories();
        for (Category c : categories) {
            model.addRow(new Object[]{c.getId(), c.getName()});
        }
    }

    private void addCategory() {
        JTextField txtCategory = UIUtils.getComponent(view, "txtCategory", JTextField.class);
        if (txtCategory == null) return;

        String name = txtCategory.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Category Name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success = categoryService.addCategory(name);
        if (success) {
            JOptionPane.showMessageDialog(view, "Category added successfully!");
            txtCategory.setText("");
            loadData();
        } else {
            JOptionPane.showMessageDialog(view, "Failed to add category. It may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
