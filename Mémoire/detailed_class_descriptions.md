# 5.2 Detailed Class Description

This section provides an in-depth analysis of the core Java classes that orchestrate the **Parfum d’Hier** Antique Shop Management System. Each layer of the architecture (Model, DAO, Service, and Controller) is represented by a primary class to illustrate the system's design patterns and logic flow.

---

## 5.2.1 Model Layer: User Class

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
        +getRole() String
        +setRole(String)
        +isActive() boolean
    }
```
*Figure 28: User Class Diagram*

**Purpose:** The `User` class is a core Data Transfer Object (DTO) that represents a system actor within the application. It serves as a central data structure for authentication, role-based access control (RBAC), and user profile management. It encapsulates identity information and security metadata (such as login failure tracking) to ensure that session management and permission checks are consistent across the web and service layers.

### Key Attributes Table:
| Attribute | Type | Explanation / Importance |
| :--- | :--- | :--- |
| `userId` | `int` | Unique identifier for each user; used as a foreign key in `Orders`, `CartItems`, and `Penalties`. |
| `email` | `String` | Unique login identifier; crucial for the authentication process and account recovery. |
| `role` | `String` | Determines the user's access level (e.g., `customer`, `archiviste`, `admin`). Controls UI visibility. |
| `failedAttempts` | `int` | Security field used to track unsuccessful login attempts to prevent brute-force attacks. |
| `lockedUntil` | `Timestamp` | Part of the temporary lockout mechanism; prevents access after multiple failed login attempts. |

### Method Description Table:
The `User` class follows the standard JavaBean pattern, primarily utilizing accessor and mutator methods to provide a secure interface for its private fields.

| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `User()` | Default constructor used by the DAO layer and reflection frameworks to instantiate empty user objects. | `void` |
| `getRole()` | Retrieves the authorization level of the user, used by `AuthFilter` to enforce page security. | `String` |
| `isActive()` | Checks if the user account is currently enabled; used during login to deny access to banned accounts. | `boolean` |

### Code Snippet:
```java
// Standard representation of the User model field encapsulation
public class User {
    private int userId;
    private String fullName;
    private String email;
    private String role;
    private boolean active;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
```

---

## 5.2.2 Data Access Layer: ItemDAO Class

### Class Box
```mermaid
classDiagram
    class ItemDAO {
        -String SELECT_JOIN
        +insertItem(Item) int
        +getItemById(int) Item
        +decrementStock(int, int)
        +getFilteredItems(...) List
        -mapItem(ResultSet) Item
    }
```
*Figure 29: ItemDAO Class Diagram*

**Purpose:** The `ItemDAO` (Data Access Object) class handles all low-level JDBC interactions for the antique inventory. It abstracts the complexity of SQL queries, including complex joins between the `items`, `categories`, and `eras` tables. It provides a clean API for the service layer to perform CRUD operations, inventory adjustments, and advanced data filtering for the public shop catalog.

### Key Attributes Table:
| Attribute | Type | Explanation / Importance |
| :--- | :--- | :--- |
| `SELECT_JOIN` | `String` (Static) | A pre-defined template for the core SQL join query to ensure consistent data fetching across all methods. |

### Method Description Table:
The `ItemDAO` implements sophisticated logic for data retrieval, including pagination and dynamic filtering.

| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getItemById(int id)` | Fetches a complete `Item` model, including its category, era, and primary image URL using a join. | `Item` |
| `decrementStock(int id, int qty)` | Executes an atomic SQL update to reduce inventory; prevents race conditions during high-traffic checkouts. | `void` |
| `getFilteredItems(...)` | Builds a dynamic SQL query based on user-selected price ranges, categories, and era filters. | `List<Item>` |

### Code Snippet:
```java
// Atomic stock update to maintain data integrity
public void decrementStock(int itemId, int quantity) throws SQLException {
    String sql = "UPDATE items SET stock_qty=stock_qty-? WHERE item_id=? AND stock_qty>=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, quantity);
        ps.setInt(2, itemId);
        ps.setInt(3, quantity);
        ps.executeUpdate();
    }
}
```

---

## 5.2.3 Business Logic Layer: OrderService Class

### Class Box
```mermaid
classDiagram
    class OrderService {
        -List STATUS_FLOW
        -CartDAO cartDAO
        -ItemDAO itemDAO
        +placeOrder(...) int
        +cancelOrder(int, ...)
        +advanceOrderStatus(...)
    }
```
*Figure 30: OrderService Class Diagram*

**Purpose:** The `OrderService` is the primary orchestrator for the checkout and order lifecycle business rules. It resides between the controllers and DAOs, ensuring that transactions are valid before they are committed to the database. It handles non-trivial logic such as validating stock availability, applying discount codes, calculating shipping fees, and enforcing the sequential "status flow" of an order.

### Key Attributes Table:
| Attribute | Type | Explanation / Importance |
| :--- | :--- | :--- |
| `STATUS_FLOW` | `List<String>` | Defines the immutable sequence of order states (Placed → Shipped → Delivered). |
| `cartDAO` | `CartDAO` | Internal dependency used to retrieve and clear user carts during transaction processing. |

### Method Description Table:
The `OrderService` focuses on transactional integrity and business rule enforcement.

| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `placeOrder(...)` | Validates input, checks inventory, calculates totals, saves the order, updates stock, and clears the cart. | `int` |
| `advanceOrderStatus(...)` | Enforces the `STATUS_FLOW` logic to ensure an order cannot bypass logical steps (e.g., skips "Packed"). | `void` |

### Code Snippet:
```java
// Transactional logic for placing an order
public int placeOrder(int userId, ...) throws Exception {
    List<CartItem> items = cartDAO.getCartItems(userId);
    // ... validation logic ...
    for (CartItem cartItem : items) {
        Item item = itemDAO.getItemById(cartItem.getItemId());
        if (item == null || item.getStockQty() < cartItem.getQuantity()) {
            throw new Exception("Stock not available for: " + cartItem.getItemName());
        }
    }
    // ... database persistence ...
    return orderId;
}
```

---

## 5.2.4 Controller Layer: AdminController Class

### Class Box
```mermaid
classDiagram
    class AdminController {
        -ReportService reportService
        -UserDAO userDAO
        +doGet(req, resp)
        +doPost(req, resp)
        -handleCategoryPost(...)
    }
```
*Figure 31: AdminController Class Diagram*

**Purpose:** The `AdminController` is a Jakarta Servlet that serves as the internal control hub for administrative and archivist actions. It handles routing for a wide range of sub-paths (e.g., `/admin/users`, `/admin/reports`) and acts as a facade that connects the dashboard views to various services and DAOs. It manages centralized error handling and flash messaging for administrative updates.

### Key Attributes Table:
| Attribute | Type | Explanation / Importance |
| :--- | :--- | :--- |
| `reportService` | `ReportService` | Provides aggregated data for the dashboard charts and financial summaries. |
| `penaltyService` | `PenaltyService` | Helper service used to process cancellation penalties for customers. |

### Method Description Table:
The `AdminController` implements a routing pattern within the `doGet` and `doPost` methods to handle multiple admin management screens.

| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(...)` | Dispatches requests to specific management views (Users, Categories, Eras) based on the URL path. | `void` |
| `handleCategoryPost(...)` | Validates and processes the creation or deletion of item categories, including dependency checks. | `void` |

### Code Snippet:
```java
// Routing logic for the administrative dashboard
protected void doGet(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
    String path = RequestUtil.path(request);
    if ("/users".equals(path)) {
        request.setAttribute("users", userDAO.getAllUsers());
        request.getRequestDispatcher("/WEB-INF/views/admin/manage-users.jsp").forward(request, response);
    }
    // ... additional routing ...
}
```
