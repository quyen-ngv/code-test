-- Sample data for testing

-- Insert sample users
INSERT INTO users (username, email, first_name, last_name, role, status, created_at, updated_at) VALUES
('admin', 'admin@example.com', 'Admin', 'User', 'ADMIN', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('manager1', 'manager1@example.com', 'Manager', 'One', 'MANAGER', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('customer1', 'customer1@example.com', 'Customer', 'One', 'CUSTOMER', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('customer2', 'customer2@example.com', 'Customer', 'Two', 'CUSTOMER', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert sample products
INSERT INTO products (name, description, price, stock_quantity, category, status, created_at, updated_at) VALUES
('Laptop', 'High-performance laptop', 999.99, 50, 'ELECTRONICS', 'AVAILABLE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Smartphone', 'Latest smartphone model', 699.99, 100, 'ELECTRONICS', 'AVAILABLE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('T-Shirt', 'Cotton t-shirt', 29.99, 200, 'CLOTHING', 'AVAILABLE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Book', 'Programming book', 49.99, 75, 'BOOKS', 'AVAILABLE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Coffee Mug', 'Ceramic coffee mug', 15.99, 150, 'HOME', 'AVAILABLE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
