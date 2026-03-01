-- ============================================================
-- Seed Data — Grocery Delivery App
-- Run AFTER schema.sql
-- ============================================================

-- ── Users ─────────────────────────────────────────────────────
-- Passwords are BCrypt of "Password@123"
INSERT INTO users (full_name, email, password, phone, role) VALUES
  ('Admin User',        'admin@grocery.com',   '$2a$10$rZ1YVUiDV8mHe9wZ5YWH.uS9yMcFLhBIMXFJzb5v3K8PZjxU3sGK6', '+911234567890', 'ADMIN'),
  ('Fresh Farms Store', 'store@freshfarms.com', '$2a$10$rZ1YVUiDV8mHe9wZ5YWH.uS9yMcFLhBIMXFJzb5v3K8PZjxU3sGK6', '+919876543210', 'STORE_OWNER'),
  ('Raj Kumar',         'raj@example.com',      '$2a$10$rZ1YVUiDV8mHe9wZ5YWH.uS9yMcFLhBIMXFJzb5v3K8PZjxU3sGK6', '+919001234567', 'CUSTOMER'),
  ('Priya Patel',       'priya@example.com',    '$2a$10$rZ1YVUiDV8mHe9wZ5YWH.uS9yMcFLhBIMXFJzb5v3K8PZjxU3sGK6', '+919007654321', 'CUSTOMER'),
  ('Ravi Delivery',     'ravi@delivery.com',    '$2a$10$rZ1YVUiDV8mHe9wZ5YWH.uS9yMcFLhBIMXFJzb5v3K8PZjxU3sGK6', '+919005554433', 'DELIVERY_AGENT');

-- ── Stores ────────────────────────────────────────────────────
INSERT INTO stores (name, owner_id, address, latitude, longitude, rating, min_order_amount, delivery_fee, estimated_delivery_minutes) VALUES
  ('Fresh Farms',    2, '12 MG Road, Bengaluru', 12.9716,  77.5946, 4.5, 100.00, 30.00, 30),
  ('Daily Basket',   2, '45 Indiranagar, Bengaluru', 12.9784, 77.6408, 4.2, 150.00, 25.00, 25);

-- ── Products ──────────────────────────────────────────────────
INSERT INTO products (name, description, price, discounted_price, unit, category, stock, rating, is_organic, store_id) VALUES
  -- Fruits
  ('Banana',      'Fresh yellow bananas',       35.00, 29.00, '1 dozen',    'Fruits',     100, 4.5, false, 1),
  ('Apple',       'Crisp Shimla apples',        120.00, 99.00,'1 kg',       'Fruits',      80, 4.8, true,  1),
  ('Mango',       'Alphonso mango',             250.00, null, '1 kg',       'Fruits',      50, 4.9, true,  1),
  ('Grapes',      'Seedless green grapes',       80.00, 65.00,'500 g',      'Fruits',      60, 4.3, false, 1),

  -- Vegetables
  ('Tomato',      'Farm fresh tomatoes',         30.00, 25.00,'1 kg',       'Vegetables', 150, 4.2, true,  1),
  ('Onion',       'Red onions',                  25.00, null, '1 kg',       'Vegetables', 200, 4.0, false, 1),
  ('Potato',      'Washed potatoes',             30.00, null, '1 kg',       'Vegetables', 300, 4.1, false, 1),
  ('Spinach',     'Organic baby spinach',        45.00, 35.00,'250 g',      'Vegetables', 80,  4.6, true,  1),
  ('Carrot',      'Organic carrots',             55.00, null, '500 g',      'Vegetables', 90,  4.4, true,  1),

  -- Dairy
  ('Amul Milk',   'Full cream milk',             28.00, null, '500 ml',     'Dairy',      200, 4.7, false, 2),
  ('Curd',        'Fresh dahi',                  40.00, null, '400 g',      'Dairy',       80, 4.5, false, 2),
  ('Paneer',      'Fresh cottage cheese',        90.00, 75.00,'200 g',      'Dairy',       60, 4.6, false, 2),
  ('Butter',      'Amul salted butter',          55.00, null, '100 g',      'Dairy',      100, 4.8, false, 2),

  -- Bakery
  ('Bread',       'Whole wheat bread',           42.00, null, '400 g loaf', 'Bakery',      70, 4.3, false, 2),
  ('Eggs',        'Farm fresh eggs',             80.00, 72.00,'12 pieces',  'Bakery',     150, 4.7, false, 2),

  -- Beverages
  ('Orange Juice','Cold-pressed orange juice',  120.00, 99.00,'1 L',        'Beverages',   40, 4.5, true,  2),
  ('Green Tea',   'Organic green tea bags',      90.00, null, '25 bags',    'Beverages',   60, 4.4, true,  2);

-- ── Addresses ─────────────────────────────────────────────────
INSERT INTO addresses (user_id, label, line1, city, state, postal_code, latitude, longitude, is_default) VALUES
  (3, 'Home', '15 Koramangala 5th Block', 'Bengaluru', 'Karnataka', '560095', 12.9279, 77.6271, true),
  (3, 'Work', '100 Whitefield Main Road',  'Bengaluru', 'Karnataka', '560066', 12.9698, 77.7499, false),
  (4, 'Home', '22 HSR Layout Sector 3',    'Bengaluru', 'Karnataka', '560102', 12.9082, 77.6476, true);

-- ── Sample Order ──────────────────────────────────────────────
INSERT INTO orders (user_id, store_id, delivery_address_id, status, total_amount, delivery_fee, payment_method, payment_status, estimated_delivery) VALUES
  (3, 1, 1, 'DELIVERED', 233.00, 30.00, 'CARD', 'PAID', NOW() - INTERVAL '2 hours');

INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price) VALUES
  (1, 1, 2,  29.00,  58.00),   -- Banana x2
  (1, 5, 3,  25.00,  75.00),   -- Tomato x3
  (1, 10, 2, 28.00,  56.00),   -- Milk x2
  (1, 14, 1, 44.00,  44.00);   -- Bread x1

-- Chat room for the order
INSERT INTO chat_rooms (id, order_id) VALUES ('order_1', 1);

INSERT INTO chat_messages (room_id, sender_id, content, type, is_read) VALUES
  ('order_1', 2, 'Your order has been confirmed!', 'ORDER_UPDATE', true),
  ('order_1', 3, 'Please add extra bag', 'TEXT', true),
  ('order_1', 2, 'Sure! On its way 🛵', 'TEXT', true);

-- ── Review ────────────────────────────────────────────────────
INSERT INTO reviews (product_id, user_id, order_id, rating, comment) VALUES
  (1, 3, 1, 5, 'Very fresh bananas, great quality!'),
  (5, 3, 1, 4, 'Tomatoes were ripe and juicy.');
