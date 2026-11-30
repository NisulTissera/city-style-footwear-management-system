package com.app.models;

public class Request {
    private int id;
    private String itemModel;
    private String customerName;
    private String reason;
    private String status;

    public Request() {
    }

    public Request(int id, String itemModel, String customerName, String reason, String status) {
        this.id = id;
        this.itemModel = itemModel;
        this.customerName = customerName;
        this.reason = reason;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemModel() {
        return itemModel;
    }

    public void setItemModel(String itemModel) {
        this.itemModel = itemModel;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
