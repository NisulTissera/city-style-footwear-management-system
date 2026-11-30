package com.app.models;

public class Manager extends Cashier {
    public Manager() {
        super();
    }

    public Manager(int id, String username, String password, String role) {
        super(id, username, password, role);
    }
}
