package com.app.models;

public class ShoeItem {
    private int id;
    private String model;
    private String brand;
    private int categoryId;
    private String size;
    private String color;
    private double price;
    private int stock;
    private int supplierId;

    public ShoeItem() {
    }

    public ShoeItem(int id, String model, String brand, int categoryId, String size, String color, double price, int stock, int supplierId) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.categoryId = categoryId;
        this.size = size;
        this.color = color;
        this.price = price;
        this.stock = stock;
        this.supplierId = supplierId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }
}
