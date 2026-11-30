package com.app.models;

public class Threshold {
    private int id;
    private int itemId;
    private int minStock;

    public Threshold() {
    }

    public Threshold(int id, int itemId, int minStock) {
        this.id = id;
        this.itemId = itemId;
        this.minStock = minStock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getMinStock() {
        return minStock;
    }

    public void setMinStock(int minStock) {
        this.minStock = minStock;
    }
}
