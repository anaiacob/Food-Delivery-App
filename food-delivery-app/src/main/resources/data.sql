-- =========================
-- USERS (ADMIN + BUYER DEMO)
-- =========================

INSERT IGNORE INTO users (id, username, password, role, enabled)
VALUES
 (1, 'admin', '$2a$10$7sQvFzJxvZr6YQZ8Qwq3aOeJ0h7LQ6k6Vx3xjZp9p4nG1PZbC', 'ADMIN', true),
 (2, 'buyer', '$2a$10$7sQvFzJxvZr6YQZ8Qwq3aOeJ0h7LQ6k6Vx3xjZp9p4nG1PZbC', 'BUYER', true);

-- parola este: admin123 / buyer123
-- bcrypt generat cu BCryptPasswordEncoder

-- =========================
-- RESTAURANTS
-- =========================

INSERT IGNORE INTO restaurants (id, name, description)
VALUES
 (1, 'Pizza House', 'Best Italian pizza in town'),
 (2, 'Burger Factory', 'Juicy burgers & crispy fries'),
 (3, 'Asian Wok', 'Authentic Asian street food');

-- =========================
-- PRODUCTS
-- =========================

INSERT IGNORE INTO products (id, name, description, price, restaurant_id)
VALUES
 (1, 'Margherita', 'Classic pizza with mozzarella', 32.00, 1),
 (2, 'Pepperoni', 'Spicy pepperoni pizza', 38.00, 1),

 (3, 'Classic Burger', 'Beef burger with cheese', 29.00, 2),
 (4, 'Double Burger', 'Double beef, double cheese', 39.00, 2),

 (5, 'Chicken Noodles', 'Wok noodles with chicken', 27.00, 3),
 (6, 'Sweet & Sour Chicken', 'Chinese classic dish', 34.00, 3);

-- =========================
-- ORDERS (OPTIONAL DEMO)
-- =========================

INSERT IGNORE INTO orders (id, order_time, user_id)
VALUES
 (1, NOW(), 2);

-- =========================
-- ORDER ITEMS (OPTIONAL DEMO)
-- =========================

INSERT IGNORE INTO order_items (id, order_id, product_id, quantity, price)
VALUES
 (1, 1, 1, 1, 32.00),
 (2, 1, 3, 2, 29.00);
