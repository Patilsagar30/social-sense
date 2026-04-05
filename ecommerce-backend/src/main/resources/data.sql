-- Sample data for testing and development

-- Insert test users
INSERT INTO users (username, email, password, first_name, last_name, is_active, created_at) VALUES
('admin', 'admin@example.com', '$2a$10$slYQmyNdGzSqu7p4PK/Iu.ZL1yP58T8eS/d3qhPqLj0jDIlJdEJ4.', 'Admin', 'User', true, UNIX_TIMESTAMP() * 1000),
('john', 'john@example.com', '$2a$10$slYQmyNdGzSqu7p4PK/Iu.ZL1yP58T8eS/d3qhPqLj0jDIlJdEJ4.', 'John', 'Doe', true, UNIX_TIMESTAMP() * 1000),
('jane', 'jane@example.com', '$2a$10$slYQmyNdGzSqu7p4PK/Iu.ZL1yP58T8eS/d3qhPqLj0jDIlJdEJ4.', 'Jane', 'Smith', true, UNIX_TIMESTAMP() * 1000);

-- Insert user roles
INSERT INTO user_roles (user_id, role) VALUES
(1, 'ROLE_ADMIN'),
(1, 'ROLE_USER'),
(2, 'ROLE_USER'),
(3, 'ROLE_USER');

-- Insert products
INSERT INTO products (name, description, price, stock_quantity, category, sku, is_available, created_at) VALUES
('Laptop Pro', 'High-performance laptop with 16GB RAM and 512GB SSD', 999.99, 50, 'Electronics', 'LAPTOP-001', true, UNIX_TIMESTAMP() * 1000),
('Wireless Mouse', 'Ergonomic wireless mouse with 3-year battery life', 29.99, 200, 'Electronics', 'MOUSE-001', true, UNIX_TIMESTAMP() * 1000),
('USB-C Cable', 'Fast charging USB-C cable with 6ft length', 12.99, 500, 'Accessories', 'CABLE-001', true, UNIX_TIMESTAMP() * 1000),
('Monitor 4K', '27-inch 4K monitor with USB-C', 349.99, 30, 'Electronics', 'MONITOR-001', true, UNIX_TIMESTAMP() * 1000),
('Keyboard Mechanical', 'RGB backlit mechanical keyboard', 79.99, 100, 'Electronics', 'KEYBOARD-001', true, UNIX_TIMESTAMP() * 1000);

-- Insert carts for users
INSERT INTO carts (user_id, created_at) VALUES
(2, UNIX_TIMESTAMP() * 1000),
(3, UNIX_TIMESTAMP() * 1000);
