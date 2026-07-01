/*
==============================================================================
 Project   : StockForge
 File      : 01_schema.sql
 Purpose   : Creates the complete database schema for the StockForge project.
 Database  : PostgreSQL
 Author    : Sourav Das
==============================================================================

Execution Order

1. Sequences
2. Tables
3. Constraints
4. Indexes

Notes

- Uses snake_case naming convention.
- Uses BIGINT surrogate primary keys.
- Uses PostgreSQL sequences.
- Uses explicit constraint names.
- Uses explicit index names.
- Intended for a fresh database.
==============================================================================
*/

/*=============================================================================
 Sequences
=============================================================================*/

CREATE SEQUENCE seq_role START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_app_user START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_supplier START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_product START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_warehouse START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_storage_location START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_inventory START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_inventory_adjustment START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_purchase_order START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_purchase_order_item START WITH 1 INCREMENT BY 1;

CREATE SEQUENCE seq_audit_log START WITH 1 INCREMENT BY 1;



/*=============================================================================
 Table : role

 Purpose:
 Stores all application roles used for Role-Based Access Control (RBAC).

 Referenced By:
 - user
=============================================================================*/
DROP TABLE role;

CREATE TABLE role
(
    role_id BIGINT NOT NULL
        DEFAULT nextval('seq_role'),

    role_code VARCHAR(50) NOT NULL,

    role_name VARCHAR(100) NOT NULL,

    description TEXT,

    CONSTRAINT pk_role
        PRIMARY KEY (role_id),

    CONSTRAINT uk_role_role_code
        UNIQUE (role_code)
);


/*=============================================================================
 Table : user

 Purpose:
 Stores all application users who can authenticate and access the system.

 Referenced By:
 - purchase_order
 - inventory_adjustment
 - audit_log

 References:
 - role
=============================================================================*/


CREATE TABLE "app_user"
(
    user_id BIGINT NOT NULL
        DEFAULT nextval('seq_app_user'),

    role_id BIGINT NOT NULL,

    username VARCHAR(50) NOT NULL,

    password_hash VARCHAR(255) NOT NULL,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(255) NOT NULL,

    phone_number VARCHAR(20),

    is_active BOOLEAN NOT NULL
        DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_app_user
        PRIMARY KEY (user_id),

    CONSTRAINT fk_app_user_role
        FOREIGN KEY (role_id)
        REFERENCES role(role_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_app_user_username
        UNIQUE (username),

    CONSTRAINT uk_app_user_email
        UNIQUE (email)
);


/*=============================================================================
 Table : supplier

 Purpose:
 Stores supplier information from whom products are procured.

 Referenced By:
 - product
 - purchase_order
=============================================================================*/

CREATE TABLE supplier
(
    supplier_id BIGINT NOT NULL
        DEFAULT nextval('seq_supplier'),

    supplier_code VARCHAR(30) NOT NULL,

    supplier_name VARCHAR(150) NOT NULL,

    contact_person VARCHAR(100) NOT NULL,

    email VARCHAR(255) NOT NULL,

    phone_number VARCHAR(20) NOT NULL,

    address TEXT NOT NULL,

    is_active BOOLEAN NOT NULL
        DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_supplier
        PRIMARY KEY (supplier_id),

    CONSTRAINT uk_supplier_code
        UNIQUE (supplier_code),

    CONSTRAINT uk_supplier_name
        UNIQUE (supplier_name)
);


/*=============================================================================
 Table : product

 Purpose:
 Stores the product master catalog.

 Referenced By:
 - inventory
 - purchase_order_item

 References:
 - supplier
=============================================================================*/

CREATE TABLE product
(
    product_id BIGINT NOT NULL
        DEFAULT nextval('seq_product'),

    supplier_id BIGINT NOT NULL,

    sku VARCHAR(50) NOT NULL,

    product_name VARCHAR(150) NOT NULL,

    description TEXT,

    category_name VARCHAR(100) NOT NULL,

    brand VARCHAR(100) NOT NULL,

    unit VARCHAR(30) NOT NULL,

    purchase_price NUMERIC(12,2) NOT NULL,

    is_active BOOLEAN NOT NULL
        DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_product
        PRIMARY KEY (product_id),

    CONSTRAINT fk_product_supplier
        FOREIGN KEY (supplier_id)
        REFERENCES supplier(supplier_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_product_sku
        UNIQUE (sku),

    CONSTRAINT chk_product_purchase_price
        CHECK (purchase_price >= 0)
);

/*=============================================================================
 Table : warehouse

 Purpose:
 Stores physical warehouses where inventory is maintained.

 Referenced By:
 - storage_location
=============================================================================*/

CREATE TABLE warehouse
(
    warehouse_id BIGINT NOT NULL
        DEFAULT nextval('seq_warehouse'),

    warehouse_code VARCHAR(30) NOT NULL,

    warehouse_name VARCHAR(150) NOT NULL,

    address TEXT NOT NULL,

    is_active BOOLEAN NOT NULL
        DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_warehouse
        PRIMARY KEY (warehouse_id),

    CONSTRAINT uk_warehouse_code
        UNIQUE (warehouse_code),

    CONSTRAINT uk_warehouse_name
        UNIQUE (warehouse_name)
);


/*=============================================================================
 Table : storage_location

 Purpose:
 Stores physical storage locations within a warehouse.

 Referenced By:
 - inventory

 References:
 - warehouse
=============================================================================*/

CREATE TABLE storage_location
(
    storage_location_id BIGINT NOT NULL
        DEFAULT nextval('seq_storage_location'),

    warehouse_id BIGINT NOT NULL,

    location_code VARCHAR(30) NOT NULL,

    location_name VARCHAR(100) NOT NULL,

    description TEXT,

    is_active BOOLEAN NOT NULL
        DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_storage_location
        PRIMARY KEY (storage_location_id),

    CONSTRAINT fk_storage_location_warehouse
        FOREIGN KEY (warehouse_id)
        REFERENCES warehouse(warehouse_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_storage_location_warehouse_code
        UNIQUE (warehouse_id, location_code)
);


/*=============================================================================
 Table : inventory

 Purpose:
 Stores the current inventory quantity of products at storage locations.

 Referenced By:
 - inventory_adjustment

 References:
 - product
 - storage_location
=============================================================================*/

CREATE TABLE inventory
(
    inventory_id BIGINT NOT NULL
        DEFAULT nextval('seq_inventory'),

    product_id BIGINT NOT NULL,

    storage_location_id BIGINT NOT NULL,

    current_quantity INTEGER NOT NULL,

    minimum_stock_level INTEGER NOT NULL,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_inventory
        PRIMARY KEY (inventory_id),

    CONSTRAINT fk_inventory_product
        FOREIGN KEY (product_id)
        REFERENCES product(product_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_inventory_storage_location
        FOREIGN KEY (storage_location_id)
        REFERENCES storage_location(storage_location_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_inventory_product_location
        UNIQUE (product_id, storage_location_id),

    CONSTRAINT chk_inventory_current_quantity
        CHECK (current_quantity >= 0),

    CONSTRAINT chk_inventory_minimum_stock
        CHECK (minimum_stock_level >= 0)
);


/*=============================================================================
 Table : purchase_order

 Purpose:
 Stores purchase orders created for suppliers.

 Referenced By:
 - purchase_order_item

 References:
 - supplier
 - app_user
=============================================================================*/

CREATE TABLE purchase_order
(
    purchase_order_id BIGINT NOT NULL
        DEFAULT nextval('seq_purchase_order'),

    po_number VARCHAR(30) NOT NULL,

    supplier_id BIGINT NOT NULL,

    created_by BIGINT NOT NULL,

    order_date DATE NOT NULL,

    expected_delivery_date DATE,

    received_date DATE,

    status VARCHAR(30) NOT NULL,

    remarks TEXT,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_purchase_order
        PRIMARY KEY (purchase_order_id),

    CONSTRAINT uk_purchase_order_po_number
        UNIQUE (po_number),

    CONSTRAINT fk_purchase_order_supplier
        FOREIGN KEY (supplier_id)
        REFERENCES supplier(supplier_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_purchase_order_app_user
        FOREIGN KEY (created_by)
        REFERENCES app_user(user_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

/*=============================================================================
 Table : purchase_order_item

 Purpose:
 Stores individual products within a purchase order.

 References:
 - purchase_order
 - product
=============================================================================*/

CREATE TABLE purchase_order_item
(
    purchase_order_item_id BIGINT NOT NULL
        DEFAULT nextval('seq_purchase_order_item'),

    purchase_order_id BIGINT NOT NULL,

    product_id BIGINT NOT NULL,

    quantity INTEGER NOT NULL,

    purchase_price NUMERIC(12,2) NOT NULL,

    CONSTRAINT pk_purchase_order_item
        PRIMARY KEY (purchase_order_item_id),

    CONSTRAINT fk_purchase_order_item_purchase_order
        FOREIGN KEY (purchase_order_id)
        REFERENCES purchase_order(purchase_order_id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT fk_purchase_order_item_product
        FOREIGN KEY (product_id)
        REFERENCES product(product_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_purchase_order_item_product
        UNIQUE (purchase_order_id, product_id),

    CONSTRAINT chk_purchase_order_item_quantity
        CHECK (quantity > 0),

    CONSTRAINT chk_purchase_order_item_purchase_price
        CHECK (purchase_price >= 0)
);

/*=============================================================================
 Table : inventory_adjustment

 Purpose:
 Stores manual inventory adjustments and their reasons.

 References:
 - inventory
 - app_user
=============================================================================*/

CREATE TABLE inventory_adjustment
(
    adjustment_id BIGINT NOT NULL
        DEFAULT nextval('seq_inventory_adjustment'),

    inventory_id BIGINT NOT NULL,

    user_id BIGINT NOT NULL,

    adjustment_type VARCHAR(30) NOT NULL,

    previous_quantity INTEGER NOT NULL,

    new_quantity INTEGER NOT NULL,

    adjustment_reason TEXT NOT NULL,

    reference_type VARCHAR(30),

    reference_id BIGINT,

    adjusted_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_inventory_adjustment
        PRIMARY KEY (adjustment_id),

    CONSTRAINT fk_inventory_adjustment_inventory
        FOREIGN KEY (inventory_id)
        REFERENCES inventory(inventory_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_inventory_adjustment_app_user
        FOREIGN KEY (user_id)
        REFERENCES app_user(user_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT chk_inventory_adjustment_previous_quantity
        CHECK (previous_quantity >= 0),

    CONSTRAINT chk_inventory_adjustment_new_quantity
        CHECK (new_quantity >= 0)
);

/*=============================================================================
 Table : audit_log

 Purpose:
 Stores important business and security events.

 References:
 - app_user
=============================================================================*/

CREATE TABLE audit_log
(
    audit_log_id BIGINT NOT NULL
        DEFAULT nextval('seq_audit_log'),

    user_id BIGINT,

    entity_name VARCHAR(50) NOT NULL,

    entity_id BIGINT NOT NULL,

    action VARCHAR(50) NOT NULL,

    status VARCHAR(20) NOT NULL,

    description TEXT NOT NULL,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_audit_log
        PRIMARY KEY (audit_log_id),

    CONSTRAINT fk_audit_log_app_user
        FOREIGN KEY (user_id)
        REFERENCES app_user(user_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL
);


/*
Indexes

*/

/* app_user */
CREATE INDEX idx_app_user_role
ON app_user(role_id);


/* product */
CREATE INDEX idx_product_supplier
ON product(supplier_id);



CREATE INDEX idx_product_category
ON product(category_name);



CREATE INDEX idx_product_brand
ON product(brand);


/* storage_location */
CREATE INDEX idx_storage_location_warehouse
ON storage_location(warehouse_id);


/*inventory*/
CREATE INDEX idx_inventory_storage_location
ON inventory(storage_location_id);


CREATE INDEX idx_inventory_current_quantity
ON inventory(current_quantity);


/* inventory_adjustment*/
CREATE INDEX idx_inventory_adjustment_inventory
ON inventory_adjustment(inventory_id);



CREATE INDEX idx_inventory_adjustment_user
ON inventory_adjustment(user_id);



CREATE INDEX idx_inventory_adjustment_adjusted_at
ON inventory_adjustment(adjusted_at);


/* purchase_order */

CREATE INDEX idx_purchase_order_supplier
ON purchase_order(supplier_id);



CREATE INDEX idx_purchase_order_created_by
ON purchase_order(created_by);



CREATE INDEX idx_purchase_order_status
ON purchase_order(status);



CREATE INDEX idx_purchase_order_order_date
ON purchase_order(order_date);


/* purchase_order_item */
CREATE INDEX idx_purchase_order_item_product
ON purchase_order_item(product_id);


/* audit_log */
CREATE INDEX idx_audit_log_user
ON audit_log(user_id);



CREATE INDEX idx_audit_log_entity
ON audit_log(entity_name, entity_id);



CREATE INDEX idx_audit_log_created_at
ON audit_log(created_at);



/* 
	Comments

*/


COMMENT ON COLUMN purchase_order_item.purchase_price IS
'Historical purchase price captured at order time.';



COMMENT ON COLUMN inventory.minimum_stock_level IS
'Threshold below which inventory is considered low.';



COMMENT ON COLUMN audit_log.entity_name IS
'Business entity affected by the action.';



COMMENT ON COLUMN inventory_adjustment.reference_type IS
'Originating business document type.';
