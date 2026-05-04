# Database Data Dictionary

This document provides a comprehensive data dictionary for the `memoire_antique_db` database, detailing every table, field, data type, constraints, and descriptions of their purpose.

| Table Name | Field Name | Data Type | Key/Constraint | Description |
| :--- | :--- | :--- | :--- | :--- |
| `users` | `user_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the user account. |
| `users` | `full_name` | `VARCHAR(100)` | `NOT NULL` | The registered full name of the user. |
| `users` | `email` | `VARCHAR(100)` | `NOT NULL, UNIQUE` | Unique email address used for authentication. |
| `users` | `phone` | `VARCHAR(15)` | `NOT NULL, UNIQUE` | Unique contact phone number. |
| `users` | `password` | `VARCHAR(255)` | `NOT NULL` | The BCrypt hashed password string. |
| `users` | `role` | `ENUM('customer','staff','admin')` | `DEFAULT 'customer'` | Access control role determining system permissions. |
| `users` | `address` | `TEXT` | - | Default physical shipping or billing address. |
| `users` | `is_active` | `TINYINT(1)` | `DEFAULT 1` | Boolean flag indicating if the account is enabled to log in. |
| `users` | `failed_attempts` | `INT` | `DEFAULT 0` | Sequential counter tracking failed login attempts. |
| `users` | `locked_until` | `DATETIME` | `DEFAULT NULL` | Expiration timestamp for temporary security lockouts. |
| `users` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The exact timestamp when the user registered. |
| `categories` | `category_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the category. |
| `categories` | `name` | `VARCHAR(100)` | `NOT NULL, UNIQUE` | The public display name of the category. |
| `categories` | `description` | `TEXT` | - | Detailed description of the category's theme. |
| `categories` | `image_url` | `VARCHAR(500)` | - | Path to the category's banner or thumbnail image. |
| `categories` | `display_order` | `INT` | `DEFAULT 0` | Numeric index used for sorting categories in the UI. |
| `categories` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the category was added. |
| `eras` | `era_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the historical era. |
| `eras` | `name` | `VARCHAR(100)` | `NOT NULL, UNIQUE` | The public display name of the era (e.g., Victorian). |
| `eras` | `period` | `VARCHAR(100)` | - | The specific chronological time span (e.g., 1837-1901). |
| `eras` | `description` | `TEXT` | - | Detailed historical context of the era. |
| `eras` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the era was added. |
| `items` | `item_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the inventory item. |
| `items` | `category_id` | `INT` | `FK -> categories(category_id), NOT NULL` | Links the item to its parent category. |
| `items` | `era_id` | `INT` | `FK -> eras(era_id)` | Links the item to a specific historical era. |
| `items` | `name` | `VARCHAR(255)` | `NOT NULL` | The catalog display name of the item. |
| `items` | `description` | `LONGTEXT` | - | Comprehensive details regarding the item's history. |
| `items` | `provenance` | `TEXT` | - | Documented origin or ownership history. |
| `items` | `condition_grade` | `ENUM(...)` | `NOT NULL` | Standardized condition grade (Mint, Excellent, Good, etc.). |
| `items` | `condition_notes` | `TEXT` | - | Specific notes detailing wear, tear, or restorations. |
| `items` | `price` | `DECIMAL(10,2)` | `NOT NULL` | The current active selling price. |
| `items` | `original_price` | `DECIMAL(10,2)` | - | Original appraisal price, used for strike-through UI. |
| `items` | `stock_qty` | `INT` | `DEFAULT 1` | Physical units available in inventory. |
| `items` | `sku` | `VARCHAR(50)` | `UNIQUE` | Internal Stock Keeping Unit identifier. |
| `items` | `origin_country` | `VARCHAR(100)` | - | Geographical country of origin. |
| `items` | `approximate_year` | `VARCHAR(50)` | - | Estimated year or specific date of creation. |
| `items` | `dimensions` | `VARCHAR(150)` | - | Physical dimensions (Height x Width x Depth). |
| `items` | `weight_kg` | `DECIMAL(6,2)` | - | Physical weight of the item in kilograms. |
| `items` | `material` | `VARCHAR(150)` | - | Primary materials composing the item. |
| `items` | `is_featured` | `TINYINT(1)` | `DEFAULT 0` | Boolean flag highlighting the item on the storefront. |
| `items` | `is_active` | `TINYINT(1)` | `DEFAULT 1` | Boolean flag indicating if the item is purchasable. |
| `items` | `added_by` | `INT` | `FK -> users(user_id), NOT NULL` | Tracks which staff member registered the item. |
| `items` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the item was registered. |
| `items` | `updated_at` | `TIMESTAMP` | `ON UPDATE CURRENT_TIMESTAMP` | Automatically updating timestamp of the last modification. |
| `item_images` | `image_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the image record. |
| `item_images` | `item_id` | `INT` | `FK -> items(item_id) ON DELETE CASCADE, NOT NULL` | Links the image to a specific inventory item. |
| `item_images` | `image_url` | `VARCHAR(500)` | `NOT NULL` | The relative path or absolute URL hosting the image. |
| `item_images` | `is_primary` | `TINYINT(1)` | `DEFAULT 0` | Boolean flag indicating the main display thumbnail. |
| `item_images` | `display_order` | `INT` | `DEFAULT 0` | Sorting index determining the gallery display sequence. |
| `cart` | `cart_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the shopping cart. |
| `cart` | `user_id` | `INT` | `FK -> users(user_id) ON DELETE CASCADE, NOT NULL, UNIQUE` | Links the cart strictly to one specific user. |
| `cart` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the cart was created. |
| `cart` | `updated_at` | `TIMESTAMP` | `ON UPDATE CURRENT_TIMESTAMP` | Automatically updating timestamp of the last cart action. |
| `cart_items` | `cart_item_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the cart line item. |
| `cart_items` | `cart_id` | `INT` | `FK -> cart(cart_id) ON DELETE CASCADE, NOT NULL` | Links the line item to the parent cart. |
| `cart_items` | `item_id` | `INT` | `FK -> items(item_id), NOT NULL` | Links the line item to the inventory item. |
| `cart_items` | `quantity` | `INT` | `DEFAULT 1` | The number of units the customer intends to purchase. |
| `cart_items` | `price_at_add` | `DECIMAL(10,2)` | `NOT NULL` | The snapshot price of the item when it was added. |
| `cart_items` | `UNIQUE KEY` | - | `(cart_id, item_id)` | Constraint preventing duplicate item entries in one cart. |
| `discounts` | `discount_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the discount campaign. |
| `discounts` | `code` | `VARCHAR(50)` | `NOT NULL, UNIQUE` | Promotional text code used by customers during checkout. |
| `discounts` | `discount_type` | `ENUM('percent','fixed')` | `NOT NULL` | The mathematical type of deduction applied. |
| `discounts` | `discount_value` | `DECIMAL(8,2)` | `NOT NULL` | The numerical value of the discount (percentage or flat). |
| `discounts` | `min_order_amount`| `DECIMAL(10,2)` | `DEFAULT 0.00` | The minimum cart subtotal required to apply the code. |
| `discounts` | `max_uses` | `INT` | `DEFAULT NULL` | Maximum global usage limit for the campaign. |
| `discounts` | `uses_count` | `INT` | `DEFAULT 0` | Counter tracking successful checkouts using this code. |
| `discounts` | `expires_at` | `DATETIME` | `DEFAULT NULL` | Expiration timestamp for the promotional campaign. |
| `discounts` | `is_active` | `TINYINT(1)` | `DEFAULT 1` | Boolean flag toggling the campaign's active status. |
| `discounts` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the discount was created. |
| `orders` | `order_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the order transaction. |
| `orders` | `user_id` | `INT` | `FK -> users(user_id), NOT NULL` | Links the order to the purchasing customer. |
| `orders` | `discount_id` | `INT` | `FK -> discounts(discount_id), DEFAULT NULL` | Links the order to an applied promotional code. |
| `orders` | `full_name` | `VARCHAR(100)` | `NOT NULL` | The billing/shipping name registered at checkout. |
| `orders` | `email` | `VARCHAR(100)` | `NOT NULL` | The contact email registered at checkout. |
| `orders` | `phone` | `VARCHAR(15)` | - | The contact phone number registered at checkout. |
| `orders` | `shipping_address`| `TEXT` | `NOT NULL` | The physical address where the order will be delivered. |
| `orders` | `subtotal` | `DECIMAL(10,2)` | `NOT NULL` | Sum of all item costs before fees or discounts. |
| `orders` | `discount_amount` | `DECIMAL(10,2)` | `DEFAULT 0.00` | Financial value deducted by applied promotions. |
| `orders` | `shipping_fee` | `DECIMAL(10,2)` | `DEFAULT 0.00` | Rate charged for delivery. |
| `orders` | `total_amount` | `DECIMAL(10,2)` | `NOT NULL` | The final, absolute amount billed to the customer. |
| `orders` | `payment_method` | `ENUM(...)` | `DEFAULT 'cod'` | Mode of payment selected by the customer. |
| `orders` | `payment_status` | `ENUM(...)` | `DEFAULT 'pending'` | Current state of the financial transaction. |
| `orders` | `order_status` | `ENUM(...)` | `DEFAULT 'placed'` | Current logistical fulfillment stage. |
| `orders` | `notes` | `TEXT` | - | Special instructions left by the customer. |
| `orders` | `tracking_number` | `VARCHAR(100)` | - | Courier tracking ID provided upon shipment. |
| `orders` | `placed_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | Exact timestamp when the order was finalized. |
| `orders` | `updated_at` | `TIMESTAMP` | `ON UPDATE CURRENT_TIMESTAMP` | Timestamp of the latest status modification. |
| `order_items` | `order_item_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the order line item. |
| `order_items` | `order_id` | `INT` | `FK -> orders(order_id) ON DELETE CASCADE, NOT NULL` | Links the line item back to the parent order. |
| `order_items` | `item_id` | `INT` | `FK -> items(item_id), NOT NULL` | Links the line item to the core inventory item. |
| `order_items` | `quantity` | `INT` | `NOT NULL` | Number of units purchased in this line. |
| `order_items` | `price_at_order` | `DECIMAL(10,2)` | `NOT NULL` | Historical price locked in at the moment of checkout. |
| `order_items` | `item_name` | `VARCHAR(255)` | `NOT NULL` | Cached catalog name preserving history. |
| `wishlist` | `wishlist_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the wishlist entry. |
| `wishlist` | `user_id` | `INT` | `FK -> users(user_id) ON DELETE CASCADE, NOT NULL` | Links the entry to the owning user. |
| `wishlist` | `item_id` | `INT` | `FK -> items(item_id) ON DELETE CASCADE, NOT NULL` | Links the entry to the saved inventory item. |
| `wishlist` | `added_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the customer saved the item. |
| `wishlist` | `UNIQUE KEY` | - | `(user_id, item_id)` | Constraint preventing duplicate saves of the same item. |
| `contact_messages` | `message_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the inquiry message. |
| `contact_messages` | `name` | `VARCHAR(100)` | `NOT NULL` | The name of the sender. |
| `contact_messages` | `email` | `VARCHAR(100)` | `NOT NULL` | The email address of the sender for replies. |
| `contact_messages` | `subject` | `VARCHAR(200)` | - | The subject line of the inquiry. |
| `contact_messages` | `message` | `TEXT` | `NOT NULL` | The core body text of the customer's message. |
| `contact_messages` | `is_read` | `TINYINT(1)` | `DEFAULT 0` | Flag indicating whether staff has reviewed the message. |
| `contact_messages` | `created_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The timestamp when the message was submitted. |
| `penalties` | `penalty_id` | `INT` | `PK, AUTO_INCREMENT` | Unique primary key identifier for the penalty record. |
| `penalties` | `user_id` | `INT` | `FK -> users(user_id), NOT NULL` | Links the penalty to the offending customer. |
| `penalties` | `order_id` | `INT` | `FK -> orders(order_id), DEFAULT NULL` | Links the penalty to a specific order infraction, if applicable. |
| `penalties` | `reason` | `VARCHAR(200)` | `NOT NULL` | Textual justification for levying the penalty fine. |
| `penalties` | `amount` | `DECIMAL(10,2)` | `NOT NULL` | The financial value of the levied fine. |
| `penalties` | `status` | `ENUM('unpaid','paid','waived')` | `DEFAULT 'unpaid'` | The current resolution state of the penalty. |
| `penalties` | `issued_at` | `TIMESTAMP` | `DEFAULT CURRENT_TIMESTAMP` | The exact timestamp when the penalty was applied. |
| `penalties` | `resolved_at` | `DATETIME` | `DEFAULT NULL` | The timestamp when the penalty was paid or cleared. |
