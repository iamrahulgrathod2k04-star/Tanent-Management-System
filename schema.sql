CREATE DATABASE IF NOT EXISTS tanent_db;
USE tanent_db;

CREATE TABLE IF NOT EXISTS admin_login (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS tenant_login (
    login_id INT AUTO_INCREMENT PRIMARY KEY,
    tenant_id INT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    FOREIGN KEY (tenant_id) REFERENCES tenants(tenant_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS tenants (
    tenant_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    room_number INT,
    rent DOUBLE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    tenant_id INT,
    amount DOUBLE,
    payment_date VARCHAR(20), -- Storing as string for simplicity based on DAO
    status VARCHAR(20),
    FOREIGN KEY (tenant_id) REFERENCES tenants(tenant_id)
);

-- Insert dummy admin
INSERT IGNORE INTO admin_login (username, password) VALUES ('admin', 'admin123');
INSERT IGNORE INTO admin_login (username, password) VALUES ('manager', 'manager123');

-- Insert dummy tenant login (will need to link to a tenant manually or handle via logic)
INSERT IGNORE INTO tenant_login (username, password) VALUES ('tenant', 'tenant123');

-- SAMPLE TENANT DATA (For manual addition)
INSERT IGNORE INTO tenants (tenant_id, name, email, phone, room_number, rent, status) 
VALUES (1, 'John Doe', 'john@example.com', '1234567890', 101, 500.00, 'ACTIVE');

INSERT IGNORE INTO tenant_login (tenant_id, username, password) 
VALUES (1, 'john', 'password123');
