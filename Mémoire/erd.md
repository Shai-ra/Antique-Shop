# Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    USERS ||--o{ ORDERS : "places"
    USERS ||--|{ CART : "has"
    USERS ||--o{ WISHLIST : "saves"
    USERS ||--o{ ITEMS : "adds (staff)"
    USERS ||--o{ PENALTIES : "receives"

    CATEGORIES ||--o{ ITEMS : "categorizes"
    ERAS ||--o{ ITEMS : "dates"

    ITEMS ||--o{ ITEM_IMAGES : "has"
    ITEMS ||--o{ CART_ITEMS : "added as"
    ITEMS ||--o{ ORDER_ITEMS : "ordered as"
    ITEMS ||--o{ WISHLIST : "saved as"

    CART ||--o{ CART_ITEMS : "contains"

    DISCOUNTS ||--o{ ORDERS : "applied to"
    
    ORDERS ||--|{ ORDER_ITEMS : "contains"
    ORDERS ||--o{ PENALTIES : "causes"

    USERS {
        int user_id PK
        varchar full_name
        varchar email UK
        varchar phone UK
        varchar password
        enum role
        text address
        tinyint is_active
        int failed_attempts
        datetime locked_until
        timestamp created_at
    }

    CATEGORIES {
        int category_id PK
        varchar name UK
        text description
        varchar image_url
        int display_order
        timestamp created_at
    }

    ERAS {
        int era_id PK
        varchar name UK
        varchar period
        text description
        timestamp created_at
    }

    ITEMS {
        int item_id PK
        int category_id FK
        int era_id FK
        varchar name
        longtext description
        text provenance
        enum condition_grade
        text condition_notes
        decimal price
        decimal original_price
        int stock_qty
        varchar sku UK
        varchar origin_country
        varchar approximate_year
        varchar dimensions
        decimal weight_kg
        varchar material
        tinyint is_featured
        tinyint is_active
        int added_by FK
        timestamp created_at
        timestamp updated_at
    }

    ITEM_IMAGES {
        int image_id PK
        int item_id FK
        varchar image_url
        tinyint is_primary
        int display_order
    }

    CART {
        int cart_id PK
        int user_id FK
        timestamp created_at
        timestamp updated_at
    }

    CART_ITEMS {
        int cart_item_id PK
        int cart_id FK
        int item_id FK
        int quantity
        decimal price_at_add
    }

    DISCOUNTS {
        int discount_id PK
        varchar code UK
        enum discount_type
        decimal discount_value
        decimal min_order_amount
        int max_uses
        int uses_count
        datetime expires_at
        tinyint is_active
        timestamp created_at
    }

    ORDERS {
        int order_id PK
        int user_id FK
        int discount_id FK
        varchar full_name
        varchar email
        varchar phone
        text shipping_address
        decimal subtotal
        decimal discount_amount
        decimal shipping_fee
        decimal total_amount
        enum payment_method
        enum payment_status
        enum order_status
        text notes
        varchar tracking_number
        timestamp placed_at
        timestamp updated_at
    }

    ORDER_ITEMS {
        int order_item_id PK
        int order_id FK
        int item_id FK
        int quantity
        decimal price_at_order
        varchar item_name
    }

    WISHLIST {
        int wishlist_id PK
        int user_id FK
        int item_id FK
        timestamp added_at
    }

    CONTACT_MESSAGES {
        int message_id PK
        varchar name
        varchar email
        varchar subject
        text message
        tinyint is_read
        timestamp created_at
    }

    PENALTIES {
        int penalty_id PK
        int user_id FK
        int order_id FK
        varchar reason
        decimal amount
        enum status
        timestamp issued_at
        datetime resolved_at
    }
```
