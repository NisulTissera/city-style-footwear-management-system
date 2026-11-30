package com.app.controllers;

import com.app.models.Category;
import com.app.models.ShoeItem;
import com.app.screens.SearchFrame;
import com.app.screens.SearchPopFrame;
import com.app.services.CategoryService;
import com.app.services.ShoeService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class SearchController {

    private final SearchPopFrame popView;
    private final ShoeService shoeService;
    private final CategoryService categoryService;

    public SearchController(SearchPopFrame popView) {
        this.popView = popView;
        this.shoeService = new ShoeService();
        this.categoryService = new CategoryService();
        initController();
    }

    private void initController() {
        populateCategories();

        JButton btnSearch = UIUtils.getComponent(popView, "btnSearch", JButton.class);
        JButton btnClear = UIUtils.getComponent(popView, "btnClear", JButton.class);

        if (btnSearch != null) btnSearch.addActionListener(e -> performSearch());
        if (btnClear != null) btnClear.addActionListener(e -> clearFields());
    }

    private void populateCategories() {
        JComboBox cmbCategory = UIUtils.getComponent(popView, "cmbCategory", JComboBox.class);
        if (cmbCategory != null) {
            cmbCategory.removeAllItems();
            cmbCategory.addItem("All");
            for (Category c : categoryService.getAllCategories()) {
                cmbCategory.addItem(c.getName());
            }
        }
        
        // Populate sizes (dummy values for now)
        JComboBox cmbSize = UIUtils.getComponent(popView, "cmbSize", JComboBox.class);
        if (cmbSize != null) {
            cmbSize.removeAllItems();
            cmbSize.addItem("All");
            String[] sizes = {"6", "7", "8", "9", "10", "11", "12"};
            for (String size : sizes) cmbSize.addItem(size);
        }
    }

    private void clearFields() {
        JTextField txtBrand = UIUtils.getComponent(popView, "txtBrand", JTextField.class);
        JTextField txtMini = UIUtils.getComponent(popView, "txtMiniPrize", JTextField.class);
        JTextField txtMax = UIUtils.getComponent(popView, "txtMaxPrize", JTextField.class);
        JTextField txtColor = UIUtils.getComponent(popView, "txtColor", JTextField.class);
        JComboBox cmbCategory = UIUtils.getComponent(popView, "cmbCategory", JComboBox.class);
        JComboBox cmbSize = UIUtils.getComponent(popView, "cmbSize", JComboBox.class);

        if (txtBrand != null) txtBrand.setText("");
        if (txtMini != null) txtMini.setText(""); // ignore min for now or implement if needed
        if (txtMax != null) txtMax.setText("");
        if (txtColor != null) txtColor.setText("");
        if (cmbCategory != null) cmbCategory.setSelectedIndex(0);
        if (cmbSize != null) cmbSize.setSelectedIndex(0);
    }

    private void performSearch() {
        JTextField txtBrand = UIUtils.getComponent(popView, "txtBrand", JTextField.class);
        JTextField txtMax = UIUtils.getComponent(popView, "txtMaxPrize", JTextField.class);
        JTextField txtColor = UIUtils.getComponent(popView, "txtColor", JTextField.class);
        JComboBox cmbCategory = UIUtils.getComponent(popView, "cmbCategory", JComboBox.class);
        JComboBox cmbSize = UIUtils.getComponent(popView, "cmbSize", JComboBox.class);

        String cat = cmbCategory != null && cmbCategory.getSelectedIndex() > 0 ? cmbCategory.getSelectedItem().toString() : null;
        String brand = txtBrand != null ? txtBrand.getText() : null;
        String size = cmbSize != null && cmbSize.getSelectedIndex() > 0 ? cmbSize.getSelectedItem().toString() : null;
        String color = txtColor != null ? txtColor.getText() : null;
        String maxPrice = txtMax != null ? txtMax.getText() : null;

        List<ShoeItem> results = shoeService.searchShoes(cat, brand, size, color, maxPrice);

        showResultsInSearchFrame(results);
    }

    private void showResultsInSearchFrame(List<ShoeItem> results) {
        SearchFrame resultFrame = new SearchFrame();
        JTable tblSearch = UIUtils.getComponent(resultFrame, "tblSearch", JTable.class);
        JButton btnClose = UIUtils.getComponent(resultFrame, "btnClose", JButton.class);

        if (tblSearch != null) {
            DefaultTableModel model = (DefaultTableModel) tblSearch.getModel();
            model.setRowCount(0); // clear existing
            for (ShoeItem shoe : results) {
                model.addRow(new Object[]{
                    shoe.getId(),
                    shoe.getModel(),
                    shoe.getBrand(),
                    shoe.getCategoryId(), // can be joined to get name
                    shoe.getSize(),
                    shoe.getPrice()
                });
            }
        }

        if (btnClose != null) {
            btnClose.addActionListener(e -> resultFrame.dispose());
        }

        resultFrame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        resultFrame.setVisible(true);
    }
}
