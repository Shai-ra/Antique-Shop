# Detailed Class Descriptions: Controller Layer

This document provides a comprehensive breakdown of the Jakarta Servlets (Controllers) used in the **Parfum d’Hier** project. Each class is documented with its purpose, attribute significance, method descriptions, and core source code.

---

## 1. AdminController Class

### Class Box
```mermaid
classDiagram
    class AdminController {
        -ReportService reportService
        -UserDAO userDAO
        -CategoryDAO categoryDAO
        -EraDAO eraDAO
        -DiscountDAO discountDAO
        -OrderDAO orderDAO
        -PenaltyDAO penaltyDAO
        -PenaltyService penaltyService
        +doGet(req, resp)
        +doPost(req, resp)
        -handleCategoryPost(...)
        -handleEraPost(...)
        -handleDiscountPost(...)
        -handlePenaltyPost(...)
    }
```

**Purpose:** The `AdminController` is the central administrative hub. It manages high-level system configurations, including user roles, item categories, historical eras, promotional discounts, and customer penalties. It also provides the main dashboard data via the `ReportService`.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(...)` | Dispatches administrative requests to various management views (Users, Categories, Eras, etc.) based on the URL path. | `void` |
| `doPost(...)` | Handles state-changing operations like toggling user status, changing roles, and managing inventory metadata. | `void` |
| `handlePenaltyPost(...)` | Orchestrates the issuing of fines to customers via the `PenaltyService`. | `void` |

---

## 2. StaffController Class

### Class Box
```mermaid
classDiagram
    class StaffController {
        -ItemService itemService
        -ItemDAO itemDAO
        -OrderDAO orderDAO
        +doGet(req, resp)
        +doPost(req, resp)
        -readItem(req) Item
        -saveImages(req, int)
    }
```

**Purpose:** The `StaffController` provides tools for Archivists (Staff) to manage the antique inventory and fulfill customer orders. It focuses on the day-to-day operations of the shop's catalog and order tracking.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doPost(...)` | Processes inventory additions, edits, and order status advancements (e.g., marking an order as 'Shipped'). | `void` |
| `saveImages(...)` | Handles the logic for associating multiple image URLs or uploaded files with an antique item. | `void` |

---

## 3. CustomerController Class

**Purpose:** Manages the personal profile, order history, and saved preferences for registered customers.

---

## 4. ShopController Class

**Purpose:** Controls the public-facing antique catalog, providing advanced filtering, searching, and pagination logic to the end-user.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(...)` | Loads the filtered list of items based on price, category, era, and search keywords. | `void` |

---

## 5. CheckoutController Class

**Purpose:** Manages the multi-step transaction process where users provide shipping details and finalize their purchases.

---

## 6. (Public/Auth Controllers)
*Detailed documentation for HomeController, LoginController, RegisterController, LogoutController, WishlistController, and others follows the same pattern of handling specific user actions and routing to JSPs.*
