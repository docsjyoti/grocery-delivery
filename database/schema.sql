-- ============================================================
-- Grocery Delivery Database Schema
-- PostgreSQL 15+
-- ============================================================

-- ── Extensions ───────────────────────────────────────────────
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pg_trgm";   -- for LIKE search index

-- ── ENUM Types ───────────────────────────────────────────────
CREATE TYPE user_role         AS ENUM ('CUSTOMER','STORE_OWNER','DELIVERY_AGENT','ADMIN');
CREATE TYPE order_status      AS ENUM ('PENDING','CONFIRMED','PREPARING','OUT_FOR_DELIVERY','DELIVERED','CANCELLED');
CREATE TYPE payment_method    AS ENUM ('CARD','COD','WALLET');
CREATE TYPE payment_status    AS ENUM ('PENDING','PAID','REFUNDED','FAILED');
CREATE TYPE product_status    AS ENUM ('ACTIVE','INACTIVE','DRAFT');
CREATE TYPE message_type      AS ENUM ('TEXT','IMAGE','ORDER_UPDATE');

-- ── users ─────────────────────────────────────────────────────
CREATE TABLE users (
    id          BIGSERIAL PRIMARY KEY,
    full_name   VARCHAR(150) NOT NULL,
    email       VARCHAR(255) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    phone       VARCHAR(20),
    avatar_url  TEXT,
    role        user_role NOT NULL DEFAULT 'CUSTOMER',
    fcm_token   TEXT,
    enabled     BOOLEAN NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_users_email ON users(email);

-- ── stores ────────────────────────────────────────────────────
CREATE TABLE stores (
    id                          BIGSERIAL PRIMARY KEY,
    name                        VARCHAR(200) NOT NULL,
    owner_id                    BIGINT NOT NULL REFERENCES users(id),
    address                     TEXT,
    image_url                   TEXT,
    latitude                    DECIMAL(10,7),
    longitude                   DECIMAL(10,7),
    rating                      DECIMAL(3,2) DEFAULT 0.00,
    min_order_amount            DECIMAL(10,2) DEFAULT 0.00,
    delivery_fee                DECIMAL(10,2) DEFAULT 0.00,
    estimated_delivery_minutes  INT DEFAULT 30,
    is_active                   BOOLEAN NOT NULL DEFAULT TRUE,
    created_at                  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- ── products ──────────────────────────────────────────────────
CREATE TABLE products (
    id               BIGSERIAL PRIMARY KEY,
    name             VARCHAR(300) NOT NULL,
    description      TEXT,
    price            DECIMAL(10,2) NOT NULL CHECK (price >= 0),
    discounted_price DECIMAL(10,2),
    unit             VARCHAR(50) NOT NULL,
    category         VARCHAR(100) NOT NULL,
    image_url        TEXT,
    stock            INT NOT NULL DEFAULT 0 CHECK (stock >= 0),
    rating           DECIMAL(3,2) NOT NULL DEFAULT 0.00,
    review_count     INT NOT NULL DEFAULT 0,
    is_organic       BOOLEAN NOT NULL DEFAULT FALSE,
    status           product_status NOT NULL DEFAULT 'ACTIVE',
    store_id         BIGINT NOT NULL REFERENCES stores(id) ON DELETE CASCADE,
    created_at       TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at       TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_products_store    ON products(store_id);
CREATE INDEX idx_products_status   ON products(status);
CREATE INDEX idx_products_search   ON products USING GIN (to_tsvector('english', name || ' ' || COALESCE(description,'')));

-- ── addresses ─────────────────────────────────────────────────
CREATE TABLE addresses (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    label       VARCHAR(50) DEFAULT 'Home',
    line1       VARCHAR(255) NOT NULL,
    line2       VARCHAR(255),
    city        VARCHAR(100) NOT NULL,
    state       VARCHAR(100),
    postal_code VARCHAR(20),
    latitude    DECIMAL(10,7),
    longitude   DECIMAL(10,7),
    is_default  BOOLEAN NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_addresses_user ON addresses(user_id);

-- ── orders ────────────────────────────────────────────────────
CREATE TABLE orders (
    id                       BIGSERIAL PRIMARY KEY,
    user_id                  BIGINT NOT NULL REFERENCES users(id),
    store_id                 BIGINT NOT NULL REFERENCES stores(id),
    delivery_address_id      BIGINT REFERENCES addresses(id),
    status                   order_status NOT NULL DEFAULT 'PENDING',
    total_amount             DECIMAL(10,2) NOT NULL,
    delivery_fee             DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    payment_method           payment_method NOT NULL,
    payment_status           payment_status NOT NULL DEFAULT 'PENDING',
    stripe_payment_intent_id VARCHAR(255),
    estimated_delivery       TIMESTAMPTZ,
    delivery_agent_id        BIGINT REFERENCES users(id),
    notes                    TEXT,
    created_at               TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at               TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_orders_user   ON orders(user_id);
CREATE INDEX idx_orders_store  ON orders(store_id);
CREATE INDEX idx_orders_status ON orders(status);

-- ── order_items ───────────────────────────────────────────────
CREATE TABLE order_items (
    id          BIGSERIAL PRIMARY KEY,
    order_id    BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id  BIGINT NOT NULL REFERENCES products(id),
    quantity    INT NOT NULL CHECK (quantity > 0),
    unit_price  DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL
);

CREATE INDEX idx_order_items_order ON order_items(order_id);

-- ── chat_rooms ────────────────────────────────────────────────
CREATE TABLE chat_rooms (
    id           VARCHAR(100) PRIMARY KEY,   -- order_{order_id}
    order_id     BIGINT REFERENCES orders(id),
    created_at   TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- ── chat_messages ─────────────────────────────────────────────
CREATE TABLE chat_messages (
    id          BIGSERIAL PRIMARY KEY,
    room_id     VARCHAR(100) NOT NULL REFERENCES chat_rooms(id),
    sender_id   BIGINT NOT NULL REFERENCES users(id),
    content     TEXT NOT NULL,
    type        message_type NOT NULL DEFAULT 'TEXT',
    is_read     BOOLEAN NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_chat_messages_room   ON chat_messages(room_id);
CREATE INDEX idx_chat_messages_sender ON chat_messages(sender_id);

-- ── reviews ───────────────────────────────────────────────────
CREATE TABLE reviews (
    id          BIGSERIAL PRIMARY KEY,
    product_id  BIGINT NOT NULL REFERENCES products(id),
    user_id     BIGINT NOT NULL REFERENCES users(id),
    order_id    BIGINT REFERENCES orders(id),
    rating      SMALLINT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    comment     TEXT,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (product_id, user_id, order_id)
);

-- ── Trigger: auto-update updated_at ─────────────────────────
CREATE OR REPLACE FUNCTION update_updated_at()
RETURNS TRIGGER AS $$
BEGIN NEW.updated_at = NOW(); RETURN NEW; END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_users_updated_at    BEFORE UPDATE ON users    FOR EACH ROW EXECUTE FUNCTION update_updated_at();
CREATE TRIGGER trg_products_updated_at BEFORE UPDATE ON products FOR EACH ROW EXECUTE FUNCTION update_updated_at();
CREATE TRIGGER trg_orders_updated_at   BEFORE UPDATE ON orders   FOR EACH ROW EXECUTE FUNCTION update_updated_at();
