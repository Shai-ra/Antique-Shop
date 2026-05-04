CREATE DATABASE IF NOT EXISTS memoire_antique_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE memoire_antique_db;

DROP TABLE IF EXISTS penalties;
DROP TABLE IF EXISTS contact_messages;
DROP TABLE IF EXISTS wishlist;
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS discounts;
DROP TABLE IF EXISTS cart_items;
DROP TABLE IF EXISTS cart;
DROP TABLE IF EXISTS item_images;
DROP TABLE IF EXISTS items;
DROP TABLE IF EXISTS eras;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(15) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('customer','staff','admin') DEFAULT 'customer',
    address TEXT,
    is_active TINYINT(1) DEFAULT 1,
    failed_attempts INT DEFAULT 0,
    locked_until DATETIME DEFAULT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    image_url VARCHAR(500),
    display_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE eras (
    era_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    period VARCHAR(100),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    category_id INT NOT NULL,
    era_id INT,
    name VARCHAR(255) NOT NULL,
    description LONGTEXT,
    provenance TEXT,
    condition_grade ENUM('Mint','Excellent','Good','Fair','Poor') NOT NULL,
    condition_notes TEXT,
    price DECIMAL(10,2) NOT NULL,
    original_price DECIMAL(10,2),
    stock_qty INT DEFAULT 1,
    sku VARCHAR(50) UNIQUE,
    origin_country VARCHAR(100),
    approximate_year VARCHAR(50),
    dimensions VARCHAR(150),
    weight_kg DECIMAL(6,2),
    material VARCHAR(150),
    is_featured TINYINT(1) DEFAULT 0,
    is_active TINYINT(1) DEFAULT 1,
    added_by INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id),
    FOREIGN KEY (era_id) REFERENCES eras(era_id),
    FOREIGN KEY (added_by) REFERENCES users(user_id)
);

CREATE TABLE item_images (
    image_id INT AUTO_INCREMENT PRIMARY KEY,
    item_id INT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    is_primary TINYINT(1) DEFAULT 0,
    display_order INT DEFAULT 0,
    FOREIGN KEY (item_id) REFERENCES items(item_id) ON DELETE CASCADE
);

CREATE TABLE cart (
    cart_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE cart_items (
    cart_item_id INT AUTO_INCREMENT PRIMARY KEY,
    cart_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT DEFAULT 1,
    price_at_add DECIMAL(10,2) NOT NULL,
    UNIQUE KEY unique_cart_item (cart_id, item_id),
    FOREIGN KEY (cart_id) REFERENCES cart(cart_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES items(item_id)
);

CREATE TABLE discounts (
    discount_id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    discount_type ENUM('percent','fixed') NOT NULL,
    discount_value DECIMAL(8,2) NOT NULL,
    min_order_amount DECIMAL(10,2) DEFAULT 0.00,
    max_uses INT DEFAULT NULL,
    uses_count INT DEFAULT 0,
    expires_at DATETIME DEFAULT NULL,
    is_active TINYINT(1) DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    discount_id INT DEFAULT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    shipping_address TEXT NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    shipping_fee DECIMAL(10,2) DEFAULT 0.00,
    total_amount DECIMAL(10,2) NOT NULL,
    payment_method ENUM('cod','bank_transfer','card') DEFAULT 'cod',
    payment_status ENUM('pending','paid','refunded') DEFAULT 'pending',
    order_status ENUM('placed','confirmed','packed','shipped','delivered','cancelled') DEFAULT 'placed',
    notes TEXT,
    tracking_number VARCHAR(100),
    placed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (discount_id) REFERENCES discounts(discount_id)
);

CREATE TABLE order_items (
    order_item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL,
    price_at_order DECIMAL(10,2) NOT NULL,
    item_name VARCHAR(255) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES items(item_id)
);

CREATE TABLE wishlist (
    wishlist_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    item_id INT NOT NULL,
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_wish (user_id, item_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES items(item_id) ON DELETE CASCADE
);

CREATE TABLE contact_messages (
    message_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    subject VARCHAR(200),
    message TEXT NOT NULL,
    is_read TINYINT(1) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE penalties (
    penalty_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    order_id INT DEFAULT NULL,
    reason VARCHAR(200) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    status ENUM('unpaid','paid','waived') DEFAULT 'unpaid',
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    resolved_at DATETIME DEFAULT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

INSERT INTO users (full_name, email, phone, password, role, address) VALUES
('Store Admin', 'admin@memoireantique.com', '9800000001', MD5('Admin@1234'), 'admin', 'Kathmandu, Nepal'),
('Curator Staff', 'staff@memoireantique.com', '9800000002', MD5('Staff@1234'), 'staff', 'Patan, Nepal'),
('Aarya Customer', 'customer@memoireantique.com', '9800000003', MD5('Customer@1234'), 'customer', 'Lazimpat, Kathmandu'),
('Elena Thorne', 'elena@example.com', '9800000004', MD5('Elena@1234'), 'customer', 'London, UK'),
('Julian Vane', 'julian@example.com', '9800000005', MD5('Julian@1234'), 'customer', 'Paris, France'),
('Marcus Sterling', 'marcus.staff@memoireantique.com', '9800000006', MD5('Staff@1234'), 'staff', 'London, UK'),
('Sophie Chen', 'sophie.staff@memoireantique.com', '9800000007', MD5('Staff@1234'), 'staff', 'Hong Kong'),
('Arthur Penhaligon', 'arthur.staff@memoireantique.com', '9800000008', MD5('Staff@1234'), 'staff', 'Edinburgh, UK'),
('Isabella Rossi', 'isabella.staff@memoireantique.com', '9800000009', MD5('Staff@1234'), 'staff', 'Florence, Italy'),
('Oliver Twist', 'oliver.customer@example.com', '9810000001', MD5('Customer@1234'), 'customer', 'London'),
('Sarah Jenkins', 'sarah.j@example.com', '9810000002', MD5('Customer@1234'), 'customer', 'New York'),
('Hiroshi Tanaka', 'tanaka@example.com', '9810000003', MD5('Customer@1234'), 'customer', 'Kyoto'),
('Marie Curie', 'marie@example.com', '9810000004', MD5('Customer@1234'), 'customer', 'Warsaw'),
('Leonardo Davinci', 'leo@example.com', '9810000005', MD5('Customer@1234'), 'customer', 'Vinci'),
('Amelia Earhart', 'amelia@example.com', '9810000006', MD5('Customer@1234'), 'customer', 'Kansas'),
('Wolfgang Mozart', 'wolfie@example.com', '9810000007', MD5('Customer@1234'), 'customer', 'Salzburg'),
('Jane Austen', 'jane@example.com', '9810000008', MD5('Customer@1234'), 'customer', 'Steventon'),
('Charles Darwin', 'charles@example.com', '9810000009', MD5('Customer@1234'), 'customer', 'Shrewsbury'),
('Nikola Tesla', 'nikola@example.com', '9810000010', MD5('Customer@1234'), 'customer', 'Smiljan');

INSERT INTO categories (name, description, image_url, display_order) VALUES
('Furniture', 'Antique chairs, tables, cabinets and writing desks.', 'https://images.unsplash.com/photo-1616627988215-6f3c44f8f787?q=80&w=1200', 1),
('Jewellery', 'Estate rings, necklaces, brooches and watches.', 'https://images.unsplash.com/photo-1515562141207-7a88fb7ce338?q=80&w=1200', 2),
('Ceramics', 'Vases, plates, figurines and porcelain pieces.', 'https://images.unsplash.com/photo-1595341595379-cf1cd0fb7fb7?q=80&w=1200', 3),
('Clocks', 'Mantel clocks, wall clocks and pocket watches.', 'https://images.unsplash.com/photo-1509048191080-d2984bad6ae5?q=80&w=1200', 4),
('Art & Prints', 'Oil paintings, watercolours, frames and prints.', 'https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=1200', 5),
('Books', 'Rare books, maps, manuscripts and ledgers.', 'https://images.unsplash.com/photo-1516979187457-637abb4f9353?q=80&w=1200', 6),
('Silverware', 'Silver cutlery, candlesticks, trays and keepsakes.', 'https://images.unsplash.com/photo-1606760227091-3dd870d97f1d?q=80&w=1200', 7),
('Textiles', 'Rugs, tapestries, linens and embroidered works.', 'https://images.unsplash.com/photo-1600166898405-da9535204843?q=80&w=1200', 8);

INSERT INTO eras (name, period, description) VALUES
('Georgian', '1714-1830', 'Symmetrical, classical forms and restrained ornament.'),
('Victorian', '1837-1901', 'Ornate design, sentimental motifs and rich materials.'),
('Edwardian', '1901-1910', 'Elegant, lighter detailing after the Victorian period.'),
('Art Nouveau', '1890-1910', 'Organic lines inspired by flowers and natural forms.'),
('Art Deco', '1920-1940', 'Bold geometry, lacquer, chrome and machine-age optimism.'),
('Mid-Century', '1940-1969', 'Functional forms and warm modern materials.'),
('Ming Dynasty', '1368-1644', 'Chinese porcelain and refined court craftsmanship.'),
('Renaissance', '1400-1600', 'Rebirth of classical learning and artistic mastery.'),
('Baroque', '1600-1750', 'Exuberant detail, grand scale and emotional intensity.'),
('Regency', '1811-1820', 'Elegant neoclassicism and Egyptian revival motifs.'),
('Belle Époque', '1871-1914', 'Optimism, peace and artistic innovation in Europe.');

INSERT INTO discounts (code, discount_type, discount_value, min_order_amount, max_uses, expires_at, is_active) VALUES
('WELCOME10', 'percent', 10.00, 50.00, 100, '2026-12-31 23:59:59', 1),
('FLAT500', 'fixed', 500.00, 5000.00, 50, '2026-06-30 23:59:59', 1),
('CURATOR20', 'percent', 20.00, 200.00, 20, '2026-05-30 23:59:59', 1),
('HERITAGE15', 'percent', 15.00, 1000.00, 200, '2026-12-31 23:59:59', 1),
('ADMIN_OFF', 'fixed', 1000.00, 10000.00, 10, '2026-04-30 23:59:59', 0);

INSERT INTO items (category_id, era_id, name, description, provenance, condition_grade, condition_notes, price, original_price, stock_qty, sku, origin_country, approximate_year, dimensions, weight_kg, material, is_featured, added_by) VALUES
(4, 5, 'Art Deco Bronze Mantel Clock', 'Black marble body with stepped bronze geometry and a crisp silvered dial.', 'Acquired from a private Paris estate with service receipts dated 1964.', 'Excellent', 'Minor patina on bronze feet, movement recently serviced.', 4250.00, 4800.00, 2, 'MA-1925-CLK', 'France', '1925', '32cm x 18cm x 12cm', 4.80, 'Marble, bronze, glass', 1, 2),
(1, 1, 'Georgian Mahogany Writing Desk', 'A compact writing desk with brass pulls, original lock plates and warm mahogany grain.', 'Formerly in a Bath townhouse collection, documented in a 1982 estate inventory.', 'Good', 'Light age marks on writing surface, structurally sound.', 6800.00, NULL, 1, 'MA-1818-DSK', 'United Kingdom', '1818', '104cm x 58cm x 84cm', 31.20, 'Mahogany, brass', 1, 2),
(7, 2, 'Victorian Sterling Silver Tea Set', 'Three-piece tea service with chased floral detail and hallmarked bases.', 'Family collection from Kent, held across four generations.', 'Excellent', 'Tiny surface scratches consistent with careful use.', 3200.00, 3600.00, 1, 'MA-1887-TEA', 'United Kingdom', '1887', 'Tray 42cm wide', 3.10, 'Sterling silver', 1, 2),
(3, 7, 'Ming Blue and White Vase', 'Porcelain vase with cobalt floral panels and balanced shoulder form.', 'Purchased from a London specialist auction in 1998 with catalogue notes.', 'Fair', 'Historic rim repair visible under close inspection.', 9200.00, NULL, 1, 'MA-1580-VAS', 'China', 'Late 16th century', 'H: 36cm', 2.70, 'Porcelain', 1, 2),
(6, 2, 'Leather-Bound Botanical Ledger', 'Handwritten botanical notes with pressed specimens and gilt spine tooling.', 'Collected by a schoolmaster in Yorkshire; inscription dated 1874.', 'Good', 'Some foxing and brittle specimen pages.', 780.00, NULL, 4, 'MA-1874-BOK', 'United Kingdom', '1874', '24cm x 18cm', 1.20, 'Paper, leather', 0, 2),
(2, 5, 'Emerald Art Deco Pendant', 'Platinum pendant with stepped emerald setting and small diamond accents.', 'Consigned from a verified family estate in Prague.', 'Mint', 'Professionally cleaned; no visible wear.', 5400.00, 5900.00, 1, 'MA-1932-JWL', 'Czech Republic', '1932', 'Pendant 4.2cm', 0.06, 'Platinum, emerald, diamond', 1, 2),
(5, 3, 'Edwardian Gilded Portrait Frame', 'Finely worked gilt frame with laurel corners and mellow aged surface.', 'Removed from an Oxford manor during conservation works.', 'Excellent', 'Original gilding with modest rubbing at high points.', 1450.00, NULL, 3, 'MA-1908-FRM', 'United Kingdom', '1908', '68cm x 54cm', 2.40, 'Giltwood', 0, 2),
(8, 2, 'Persian Crimson Tapestry', 'Dense hand-woven field with indigo border and warm crimson centre.', 'Private textile collection, Zurich, conservation cleaned in 2019.', 'Good', 'Small stabilized fray on one corner.', 21000.00, NULL, 1, 'MA-1850-TEX', 'Iran', 'c. 1850', '210cm x 138cm', 6.50, 'Wool, natural dyes', 1, 2),
(1, 2, 'Victorian Walnut Bookcase', 'Hand-carved walnut with glazed doors and adjustable shelving.', 'Estate sale in Yorkshire, provenance back to 1890.', 'Excellent', 'Minor scuffs on base.', 5200.00, 5800.00, 1, 'MA-1890-BKC', 'UK', '1890', '120cm x 40cm x 210cm', 85.00, 'Walnut, glass', 1, 2),
(2, 3, 'Edwardian Sapphire Brooch', 'Intricate filigree work with a central cornflower blue sapphire.', 'Consigned from a private collector in Edinburgh.', 'Mint', 'Professionally polished.', 3800.00, NULL, 1, 'MA-1905-BRC', 'UK', '1905', '4cm diameter', 0.02, 'Gold, sapphire', 0, 2),
(3, 4, 'Art Nouveau Majolica Vase', 'Flowing organic forms with dragonfly and lily pad motifs.', 'Found in a Brussels antique market.', 'Good', 'Small glaze pop on handle.', 1200.00, 1450.00, 1, 'MA-1895-VAS', 'Belgium', '1895', 'H: 28cm', 1.80, 'Ceramic', 1, 2),
(4, 1, 'Georgian Bracket Clock', 'Mahogany case with brass inlay and a circular enamel dial.', 'Formerly in a London clockmaker''s private collection.', 'Excellent', 'Fully restored movement.', 7500.00, NULL, 1, 'MA-1790-CLK', 'UK', '1790', '30cm x 20cm x 45cm', 12.00, 'Mahogany, brass', 1, 2),
(5, 5, 'Art Deco Bronze Statue', 'Stylized gazelle in motion, mounted on a tiered marble base.', 'Acquired from a gallery in Nice.', 'Excellent', 'Original patina preserved.', 2900.00, 3200.00, 1, 'MA-1930-STA', 'France', '1930', '40cm wide', 8.50, 'Bronze, marble', 1, 2),
(6, 2, 'First Edition Oliver Twist', 'Rare 1838 three-volume set in original cloth binding.', 'Book fair in London, verified by independent appraiser.', 'Fair', 'Spine wear and slight foxing.', 12000.00, NULL, 1, 'MA-1838-BOK', 'UK', '1838', 'Octavo', 1.50, 'Paper, cloth', 1, 2),
(7, 1, 'Silver Candelabra Set', 'A pair of ornate silver-plated candelabras with scroll arms.', 'Heirloom from an estate in Surrey.', 'Good', 'Some tarnishing, structurally perfect.', 1850.00, 2100.00, 2, 'MA-1820-CAN', 'UK', '1820', 'H: 35cm', 4.20, 'Silver plate', 0, 2),
(8, 6, 'Mid-Century Modern Rug', 'Geometric abstract pattern in earth tones, hand-tufted wool.', 'Mid-century design collection, Denmark.', 'Excellent', 'Freshly cleaned.', 3400.00, NULL, 1, 'MA-1960-RUG', 'Denmark', '1960', '300cm x 200cm', 14.00, 'Wool', 0, 2),
(1, 1, 'Regency Mahogany Dining Table', 'Extending pedestal table with flame mahogany veneers and brass caps.', 'Removed from a country house in Sussex.', 'Good', 'Minor surface scratches consistent with use.', 8900.00, 9500.00, 1, 'MA-1815-TAB', 'UK', '1815', '240cm x 110cm', 110.00, 'Mahogany, brass', 1, 2),
(2, 2, 'Victorian Gold Locket', 'Elaborately engraved locket with scrollwork and seed pearl accents.', 'Estate of a Victorian aristocrat, documented in family records.', 'Excellent', 'No visible damage, original hinge.', 1850.00, NULL, 1, 'MA-1875-LKT', 'UK', '1875', '4cm x 3cm', 0.01, 'Gold, seed pearls', 1, 2),
(3, 9, 'Baroque Delftware Tile Set', 'Hand-painted tin-glazed tiles featuring biblical scenes.', 'Salvaged from a 17th-century Dutch canal house.', 'Fair', 'Chips on corners, glaze crazing.', 2400.00, NULL, 12, 'MA-1680-TIL', 'Netherlands', '1680', '13cm x 13cm each', 0.30, 'Ceramic', 0, 2),
(4, 10, 'Regency Carriage Clock', 'Compact brass case with bevelled glass and original escapement.', 'Private collection, Vienna.', 'Excellent', 'Serviced and keeping perfect time.', 3200.00, 3600.00, 1, 'MA-1812-CLK', 'Austria', '1812', '12cm x 8cm x 7cm', 1.20, 'Brass, glass', 1, 2),
(5, 5, 'Art Deco Silver Cocktail Shaker', 'Streamline Moderne design with stepped lid and polished finish.', 'Acquired from a New York socialite''s estate.', 'Mint', 'Unused condition, professionally polished.', 2100.00, NULL, 1, 'MA-1935-SHK', 'USA', '1935', 'H: 25cm', 0.80, 'Silver', 1, 2),
(6, 11, 'Belle Époque Fashion Plate', 'Hand-coloured lithograph of Parisian high fashion.', 'Antique shop in Montmartre, Paris.', 'Excellent', 'Framed under museum glass.', 450.00, 550.00, 4, 'MA-1902-PRT', 'France', '1902', '35cm x 25cm', 0.50, 'Paper, ink', 0, 2),
(7, 8, 'Renaissance Silver Chalice', 'Exquisitely chased silver chalice with religious iconography.', 'Formerly in a Vatican-authorized diocesan treasury.', 'Good', 'Modest wear to high-relief areas.', 14500.00, NULL, 1, 'MA-1540-CHA', 'Italy', '1540', 'H: 18cm', 0.90, 'Silver', 1, 2),
(8, 9, 'Baroque Silk Tapestry Fragment', 'Detailed floral weave with metallic gold threads.', 'Part of a large tapestry once hanging in a Spanish castle.', 'Fair', 'Fragile edges, stabilized with linen backing.', 3800.00, 4500.00, 1, 'MA-1650-TEX', 'Spain', '1650', '60cm x 45cm', 1.10, 'Silk, gold thread', 0, 2);

INSERT INTO item_images (item_id, image_url, is_primary, display_order) VALUES
(1, 'https://images.unsplash.com/photo-1509048191080-d2984bad6ae5?q=80&w=1200', 1, 1),
(2, 'assets/images/image_7c469fc3-1e09-484d-81e2-d392c0b2743b_1200x1200_crop_center.webp', 1, 1),
(3, 'https://images.unsplash.com/photo-1606760227091-3dd870d97f1d?q=80&w=1200', 1, 1),
(4, 'assets/images/s-l1200.jpg', 1, 1),
(5, 'https://images.unsplash.com/photo-1516979187457-637abb4f9353?q=80&w=1200', 1, 1),
(6, 'https://images.unsplash.com/photo-1515562141207-7a88fb7ce338?q=80&w=1200', 1, 1),
(7, 'https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=1200', 1, 1),
(8, 'https://images.unsplash.com/photo-1600166898405-da9535204843?q=80&w=1200', 1, 1),
(9, 'https://pollinations.ai/p/Victorian%20Walnut%20Bookcase%20antique%20hand-carved%20library%20furniture?width=1200&height=800&seed=1', 1, 1),
(10, 'https://pollinations.ai/p/Edwardian%20Sapphire%20Brooch%20antique%20jewelry%20filigree%20gold?width=1200&height=800&seed=2', 1, 1),
(11, 'https://pollinations.ai/p/Art%20Nouveau%20Majolica%20Vase%20dragonfly%20lily%20pad%20ceramic?width=1200&height=800&seed=3', 1, 1),
(12, 'https://pollinations.ai/p/Georgian%20Bracket%20Clock%20antique%20mahogany%20brass%20enamel%20dial?width=1200&height=800&seed=4', 1, 1),
(13, 'https://pollinations.ai/p/Art%20Deco%20Bronze%20Statue%20gazelle%20marble%20base%20sculpture?width=1200&height=800&seed=5', 1, 1),
(14, 'https://pollinations.ai/p/Antique%20First%20Edition%20Book%20Oliver%20Twist%20Victorian%20binding?width=1200&height=800&seed=6', 1, 1),
(15, 'https://pollinations.ai/p/Silver%20Candelabra%20Set%20antique%20Georgian%20ornate%20silverplate?width=1200&height=800&seed=7', 1, 1),
(16, 'https://pollinations.ai/p/Mid-Century%20Modern%20Rug%20geometric%20abstract%20wool%20tufted?width=1200&height=800&seed=8', 1, 1),
(17, 'https://pollinations.ai/p/Regency%20Mahogany%20Dining%20Table%20antique%20pedestal%20brass%20caps?width=1200&height=800&seed=9', 1, 1),
(18, 'https://pollinations.ai/p/Victorian%20Gold%20Locket%20antique%20engraved%20seed%20pearl?width=1200&height=800&seed=10', 1, 1),
(19, 'https://pollinations.ai/p/Baroque%20Delftware%20Tile%20Set%20antique%20Dutch%20tin%20glazed?width=1200&height=800&seed=11', 1, 1),
(20, 'https://pollinations.ai/p/Regency%20Carriage%20Clock%20antique%20brass%20case%20enamel%20dial?width=1200&height=800&seed=12', 1, 1),
(21, 'https://pollinations.ai/p/Art%20Deco%20Silver%20Cocktail%20Shaker%20antique%20streamline%20moderne?width=1200&height=800&seed=13', 1, 1),
(22, 'https://pollinations.ai/p/Belle%20Epoque%20Fashion%20Plate%20antique%20Parisian%20lithograph?width=1200&height=800&seed=14', 1, 1),
(23, 'https://pollinations.ai/p/Renaissance%20Silver%20Chalice%20antique%20chased%20religious?width=1200&height=800&seed=15', 1, 1),
(24, 'https://pollinations.ai/p/Baroque%20Silk%20Tapestry%20Fragment%20antique%20gold%20thread?width=1200&height=800&seed=16', 1, 1);

INSERT INTO contact_messages (name, email, subject, message) VALUES
('Jane Doe', 'jane.doe@example.com', 'Inquiry about Ming Vase', 'Hello, I am interested in the Ming Blue and White Vase. Is the provenance documentation included?'),
('Richard Roe', 'richard.roe@example.com', 'Shipping to USA', 'Do you offer insured international shipping for fragile items like clocks?'),
('Clara Oswald', 'clara@example.com', 'Restoration Services', 'Does Mémoire Antique offer restoration services for Victorian furniture?'),
('Sam Wilson', 'sam.w@example.com', 'Art Deco Statue', 'I would like to know if the Art Deco Bronze Statue is signed by the artist.');

INSERT INTO penalties (user_id, reason, amount, status) VALUES
(3, 'Late payment for Art Deco Clock', 50.00, 'unpaid'),
(4, 'Failed pickup fee', 25.00, 'paid');
