-- Add soft delete support to products
ALTER TABLE products ADD COLUMN deleted BOOLEAN NOT NULL DEFAULT FALSE;

-- Regular index (H2 compatible - no WHERE clause)
CREATE INDEX idx_products_active ON products(id);

-- Index for name search
CREATE INDEX idx_products_name_lower ON products(lower(name));