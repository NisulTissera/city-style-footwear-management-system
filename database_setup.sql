IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'citystyle_footwear')
BEGIN
  CREATE DATABASE citystyle_footwear;
END;
GO

USE citystyle_footwear;
GO

-- Drop tables in reverse dependency order
IF OBJECT_ID('thresholds', 'U') IS NOT NULL DROP TABLE thresholds;
IF OBJECT_ID('requests', 'U') IS NOT NULL DROP TABLE requests;
IF OBJECT_ID('shoes', 'U') IS NOT NULL DROP TABLE shoes;
IF OBJECT_ID('suppliers', 'U') IS NOT NULL DROP TABLE suppliers;
IF OBJECT_ID('categories', 'U') IS NOT NULL DROP TABLE categories;
IF OBJECT_ID('users', 'U') IS NOT NULL DROP TABLE users;

CREATE TABLE users(
    id INT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

INSERT INTO users (username, password, role) VALUES
('admin','admin123','manager'),
('cashier1','cash123','cashier'),
('cashier2','cash123','cashier');

CREATE TABLE categories(
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

INSERT INTO categories(name) VALUES
('Sneakers'),
('Loafers'),
('Heels'),
('Sandals'),
('Boots'),
('Kids');

CREATE TABLE suppliers(
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    address VARCHAR(200)
);

INSERT INTO suppliers (name, phone, email, address) VALUES
('Nike Inc.', '555-1234', 'supply@nike.com', '123 Nike Way'),
('Adidas Corp.', '555-5678', 'supply@adidas.com', '456 Adidas Blvd'),
('Puma Global', '555-9012', 'contact@puma.com', '789 Puma St');

CREATE TABLE shoes(
    id INT IDENTITY(1,1) PRIMARY KEY,
    model VARCHAR(100) NOT NULL,
    brand VARCHAR(100) NOT NULL,
    category_id INT,
    size VARCHAR(10),
    color VARCHAR(50),
    price FLOAT NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    supplier_id INT,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id) ON DELETE SET NULL
);

INSERT INTO shoes (model, brand, category_id, size, color, price, stock, supplier_id) VALUES
('Air Force 1', 'Nike', 1, '10', 'White', 99.99, 50, 1),
('Stan Smith', 'Adidas', 1, '9', 'White/Green', 85.00, 30, 2),
('Suede Classic', 'Puma', 1, '11', 'Black', 65.00, 25, 3),
('Classic Leather', 'Reebok', 1, '8', 'White', 75.00, 15, NULL),
('Air Max 90', 'Nike', 1, '10.5', 'Red/Grey', 120.00, 40, 1);

CREATE TABLE requests(
    id INT IDENTITY(1,1) PRIMARY KEY,
    item_model VARCHAR(100) NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    reason VARCHAR(200),
    status VARCHAR(20) DEFAULT 'Pending'
);

INSERT INTO requests (item_model, customer_name, reason, status) VALUES
('Nike Air','John','Return request','Pending'),
('Adidas Runner','Sara','Exchange request','Pending');

CREATE TABLE thresholds(
    id INT IDENTITY(1,1) PRIMARY KEY,
    item_id INT NOT NULL,
    min_stock INT NOT NULL DEFAULT 10,
    FOREIGN KEY (item_id) REFERENCES shoes(id) ON DELETE CASCADE
);

INSERT INTO thresholds (item_id, min_stock) VALUES
(1, 15),
(2, 10);
