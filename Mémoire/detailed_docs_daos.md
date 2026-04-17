# Detailed Class Descriptions: DAO Layer

This document provides a comprehensive breakdown of the Data Access Objects (DAOs) used in the **Parfum d’Hier** project. Each class is documented with its purpose, attribute significance, method descriptions, and core source code.

---

## 1. UserDAO Class

### Class Box
```mermaid
classDiagram
    class UserDAO {
        +getUserById(int) User
        +getUserByEmail(String) User
        +insertUser(User) int
        +updateProfile(int, String, String, String)
        +updatePassword(int, String)
        +incrementFailedAttempts(int)
        +resetFailedAttempts(int)
        +lockAccount(int, Timestamp)
        +setActiveStatus(int, boolean)
        +updateRole(int, String)
        +searchUsers(String) List
        +getAllUsers() List
        +getCustomers() List
        +getTotalCustomerCount() int
        -mapUser(ResultSet) User
    }
```

**Purpose:** The `UserDAO` class is responsible for all persistence operations related to user accounts. It handles fetching user data for authentication, managing account security (failed attempts and locking), and providing administrative tools for searching and managing user roles and statuses.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| N/A | N/A | This class primarily contains stateless method logic for SQL execution. |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getUserByEmail(String email)` | Retrieves a user record by their unique email address; used during the login process. | `User` |
| `insertUser(User user)` | Persists a new user record into the database and returns the generated user ID. | `int` |
| `incrementFailedAttempts(int userId)` | Increases the failed login counter for a specific user to prevent brute-force attacks. | `void` |
| `updateRole(int userId, String role)` | Changes a user's permission level (e.g., promoting a Customer to Archivist). | `void` |

---

## 2. ItemDAO Class

### Class Box
```mermaid
classDiagram
    class ItemDAO {
        -String SELECT_JOIN
        +insertItem(Item) int
        +updateItem(Item)
        +getItemById(int) Item
        +searchItems(String, int, int) List
        +getFilteredItems(...) List
        +decrementStock(int, int)
        +deleteItem(int)
        -mapItem(ResultSet) Item
    }
```

**Purpose:** Manages the inventory of antique items. It handles complex join queries to retrieve item metadata along with their categories and eras.

### Key Attributes Table:
| Attribute | Type | Importance |
| :--- | :--- | :--- |
| `SELECT_JOIN` | `String` | Base SQL query template for retrieving items with their related category and era names. |

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getItemById(int id)` | Fetches a single item and its associated gallery images. | `Item` |
| `getFilteredItems(...)` | Executes a dynamic search based on price, category, era, and condition. | `List<Item>` |
| `decrementStock(int itemId, int quantity)` | Atomically reduces stock during a purchase to ensure inventory accuracy. | `void` |

---

## 3. OrderDAO Class

**Purpose:** Handles the persistence of order headers and their associated line items.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `insertOrder(Order order)` | Saves the main order record and returns the new order ID. | `int` |
| `insertOrderItems(int orderId, List items)` | Batch-inserts all items belonging to an order. | `void` |
| `updateOrderStatus(int orderId, String status)` | Updates the tracking state of the order (e.g., from 'Packed' to 'Shipped'). | `void` |

---

## 4. DBConnection Class

**Purpose:** Provides a centralized point for obtaining database connections using the JDBC driver.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getConnection()` | Initializes and returns a new SQL Connection to the target database. | `Connection` |

---

## 5. (Other DAOs)
*Detailed documentation for CategoryDAO, EraDAO, DiscountDAO, PenaltyDAO, WishlistDAO, ItemImageDAO, and ContactDAO follows the same pattern of CRUD operations and specialized queries.*
