# Detailed Class Descriptions: Model Layer

This document provides a comprehensive breakdown of the domain models used in the **Parfum d’Hier** project. Each class is documented with its purpose, attribute significance, method descriptions, and core source code.

---

## 1. User Class

### Class Box
```mermaid
classDiagram
    class User {
        -int userId
        -String fullName
        -String email
        -String phone
        -String password
        -String role
        -String address
        -boolean active
        -int failedAttempts
        -Timestamp lockedUntil
        -Timestamp createdAt
        +User()
        +getUserId() int
        +setUserId(int)
        +getFullName() String
        +setFullName(String)
        +getEmail() String
        +setEmail(String)
        +getPhone() String
        +setPhone(String)
        +getPassword() String
        +setPassword(String)
        +getRole() String
        +setRole(String)
        +getAddress() String
        +setAddress(String)
        +isActive() boolean
        +setActive(boolean)
        +getFailedAttempts() int
        +setFailedAttempts(int)
        +getLockedUntil() Timestamp
        +setLockedUntil(Timestamp)
        +getCreatedAt() Timestamp
        +setCreatedAt(Timestamp)
    }
```

**Purpose:** The `User` class is the primary entity for identity management. it encapsulates all data required for authentication, authorization, and personal profile management for Customers, Archivists, and Administrators.

### Key Attributes Table:
| Attribute | Type | Explanation / Importance |
| :--- | :--- | :--- |
| `userId` | `int` | Unique primary key for identifying the user across the system. |
| `email` | `String` | The unique identifier used for login and communications. |
| `role` | `String` | Defines the access control level (Customer, Archivist, Admin). |
| `active` | `boolean` | Flag to enable or disable account access without deleting the data. |
| `failedAttempts` | `int` | Counter for security logic to prevent unauthorized brute-force access. |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `User()` | Default constructor for initializing an empty User instance. | `void` |
| `getRole()` | Accessor for the user's permission level. | `String` |
| `isActive()` | Accessibility check for the account status. | `boolean` |

### Code Snippet:
```java
public class User {
    private int userId;
    private String fullName;
    private String email;
    private String role;
    private boolean active;

    public User() {
    }
}
```

---

## 2. Item Class

### Class Box
```mermaid
classDiagram
    class Item {
        -int itemId
        -int categoryId
        -Integer eraId
        -String name
        -String description
        -String provenance
        -String conditionGrade
        -double price
        -int stockQty
        -List~ItemImage~ images
        +Item()
        +getItemId() int
        +getName() String
        +getPrice() double
        +getStockQty() int
        +getImages() List
    }
```

**Purpose:** Represents an antique item in the shop inventory. It contains detailed metadata about the item's origin, condition, and pricing.

### Key Attributes Table:
| Attribute | Type | Explanation / Importance |
| :--- | :--- | :--- |
| `itemId` | `int` | Unique ID for the antique inventory record. |
| `price` | `double` | The current selling price of the item. |
| `stockQty` | `int` | Tracks available inventory for purchase. |
| `provenance` | `String` | Documented history or origin of the antique. |
| `images` | `List` | A collection of related images for the item's visual gallery. |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Item()` | Constructor for creating a new inventory object. | `void` |
| `getPrice()` | Returns the monetary value of the item. | `double` |
| `getImages()` | Returns the list of associated image URLs. | `List<ItemImage>` |

### Code Snippet:
```java
public class Item {
    private int itemId;
    private String name;
    private double price;
    private int stockQty;
    private List<ItemImage> images = new ArrayList<ItemImage>();

    public Item() {
    }
}
```

---

## 3. Category Class

**Purpose:** Organizes items into logical groups for easier discovery and catalog management.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `categoryId` | `int` | Identifier for the category group. |
| `name` | `String` | Display name (e.g., Furniture, Paintings). |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Category()` | Default constructor. | `void` |
| `getName()` | Returns the category label. | `String` |

---

## 4. Era Class

**Purpose:** Associates items with specific historical periods, adding value through specialized context.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `eraId` | `int` | Identifier for the historical period. |
| `name` | `String` | Name of the era (e.g., Victoria, Renaissance). |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Era()` | Default constructor. | `void` |
| `getName()` | Returns the era name. | `String` |

---

## 5. Order Class

**Purpose:** Encapsulates a finalized purchase transaction, including all customer and payment metadata.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `orderId` | `int` | Unique receipt number for the order. |
| `totalAmount` | `double` | The final amount including shipping and discounts. |
| `orderStatus` | `String` | Current fulfillment stage (Placed, Shipped, etc.). |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Order()` | Default constructor. | `void` |
| `getTotalAmount()` | Returns final cost. | `double` |

---

## 6. OrderItem Class

**Purpose:** Represents a specific instance of an item within an order, capturing the historical price.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `priceAtOrder` | `double` | The price the customer paid, independent of current inventory fluctuations. |

---

## 7. CartItem Class

**Purpose:** Tracks items selected by a user prior to beginning the checkout process.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `quantity` | `int` | How many units the user wishes to purchase. |

---

## 8. Discount Class

**Purpose:** Manages promotional campaign logic and code validation.

---

## 9. Penalty Class

**Purpose:** Records customer behavior violations and related fines.

---

## 10. Wishlist Class

**Purpose:** Allows users to save items for future consideration.

---

## 11. ItemImage Class

**Purpose:** Stores URLs for the multiple images associated with an antique item.

---

## 12. ContactMessage Class

**Purpose:** Represents an inquiry submitted through the public website's contact form.
