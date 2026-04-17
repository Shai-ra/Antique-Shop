# Detailed Class Descriptions: Service Layer

This document providing a comprehensive breakdown of the internal service components used in the **Parfum d’Hier** project. Each class is documented with its purpose, attribute significance, method descriptions, and core source code.

---

## 1. AuthService Class

### Class Box
```mermaid
classDiagram
    class AuthService {
        -int MAX_ATTEMPTS
        -long LOCK_MINUTES
        -UserDAO userDAO
        +login(String, String) User
        +register(String, String, String, String, String)
        +changePassword(int, String, String, String)
    }
```

**Purpose:** The `AuthService` manages the security lifecycle of users. It handles authentication logic, account registration, password updates, and temporary account lockouts to prevent unauthorized access.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `MAX_ATTEMPTS` | `int` | Security threshold for consecutive failed login attempts before a lockout is triggered. |
| `LOCK_MINUTES` | `long` | Duration in minutes for which an account remains locked after reaching the attempt threshold. |
| `userDAO` | `UserDAO` | Dependency used to interact with user data and security fields in the database. |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `login(String email, String pwd)` | Validates user credentials, checks account status, and manages failed attempt counters. | `User` |
| `register(...)` | Validates new user input (Regex checks) and hashes passwords before storing them via DAO. | `void` |
| `changePassword(...)` | Securely updates an existing user's password after verifying their current one. | `void` |

### Code Snippet:
```java
// Security logic for account lockout management
if (!PasswordUtil.verify(password, user.getPassword())) {
    int attempts = user.getFailedAttempts() + 1;
    userDAO.incrementFailedAttempts(user.getUserId());
    if (attempts >= MAX_ATTEMPTS) {
        Timestamp until = new Timestamp(System.currentTimeMillis() + LOCK_MINUTES * 60 * 1000);
        userDAO.lockAccount(user.getUserId(), until);
        throw new Exception("Account locked for 15 minutes.");
    }
}
```

---

## 2. OrderService Class

### Class Box
```mermaid
classDiagram
    class OrderService {
        -List STATUS_FLOW
        -CartDAO cartDAO
        -ItemDAO itemDAO
        -OrderDAO orderDAO
        -DiscountDAO discountDAO
        +placeOrder(...) int
        +cancelOrder(int, int, String)
        +advanceOrderStatus(int, String, String)
    }
```

**Purpose:** The `OrderService` coordinates the complex transaction logic of purchasing antiques. It ensures that stock, discounts, and payments are correctly handled in a single logical operation.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `placeOrder(...)` | Validates stock availability, applies discounts, creates order records, and adjusts inventory levels. | `int` |
| `cancelOrder(...)` | Reverses an order, restoring item stock and updating the order status to 'cancelled'. | `void` |
| `advanceOrderStatus(...)` | Enforces a strict linear flow for order fulfillment (Placed -> Packed -> Shipped -> Delivered). | `void` |

---

## 3. CartService Class

**Purpose:** Manages the user's shopping cart and handles promotional discount calculations.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `addToCart(...)` | Verifies item availability and adds it to the user's persistent cart. | `void` |
| `calculateTotals(...)` | Computes the final pricing including shipping and valid promotional discounts. | `CartTotals` |

---

## 4. ReportService Class

**Purpose:** Aggregates data from multiple DAOs to provide high-level summaries for the management dashboard.

---

## 5. ItemService Class

**Purpose:** Orchestrates item-related business rules, such as input validation for new inventory and complex search scenarios.

---

## 6. PenaltyService Class

**Purpose:** Implements rules for issuing fines to customers for cancellations or policy violations.
