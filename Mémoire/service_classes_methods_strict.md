# Service Classes: Strict Method Descriptions

This document provides a strictly detailed breakdown of every method for all business logic classes within the `service` package. These classes act as the intermediaries between the controllers and DAOs, encapsulating complex transactional workflows and validation logic.

---

## 1. AuthService
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `login(String email, String password)` | Authenticates a user. Validates input, verifies the email exists, checks if the account is active or temporarily locked. Uses `PasswordUtil` to verify the BCrypt hash. Manages the sequential failed attempt counter and triggers a 15-minute lockout if the maximum limit (5) is reached. | `User` |
| `register(String fullName, String email, String phone, String password, String confirm)` | Processes a new customer registration. Validates names, emails, phone limits, and strong password constraints (uppercase, number, special char). Verifies uniqueness of email and phone before hashing the password and delegating to the DAO for insertion. | `void` |
| `changePassword(int userId, String oldPassword, String newPassword, String confirm)` | Updates an existing user's password. Requires verification of the old password hash before validating and hashing the new password. | `void` |

---

## 2. CartService
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `addToCart(int userId, int itemId, int quantity)` | Validates item availability and ensures the requested quantity doesn't exceed the active physical stock (accounting for what is already in the user's cart). Executes multiple inserts or upserts via the DAO. | `void` |
| `removeFromCart(int userId, int itemId)` | Removes an item from the cart entirely by resolving the user's active cart ID and executing the deletion. | `void` |
| `updateQuantity(int userId, int itemId, int quantity)` | Modifies the precise count of an item in the cart. Re-validates the requested quantity against the active catalog stock before committing the change. | `void` |
| `calculateTotals(int userId, String discountCode)` | Dynamically computes the financial metrics for a user's cart. Evaluates subtotal, validates any applied discount codes (calculating percentage or flat deductions), assesses a conditional shipping fee based on subtotal limits, and returns a structured `CartTotals` object. | `CartTotals` |
| `getCartItems(int userId)` | Helper method to cleanly retrieve the user's fully populated cart item list. | `List<CartItem>` |
| `validateDiscount(Discount discount, double subtotal)` | Checks a `Discount` entity against multiple business rules: active status, expiration timestamps, minimum cart subtotal requirements, and global usage limits. Throws descriptive exceptions upon violation. | `void` |

---

## 3. ItemService
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `saveNewItem(Item item)` | Invokes standard validation constraints on a newly populated `Item` entity, forces the `active` flag to true, and delegates insertion to the DAO, returning the new database primary key. | `int` |
| `updateItem(Item item)` | Invokes standard validation constraints on a modified `Item` entity before committing the changes to the database. | `void` |
| `validateItem(Item item)` | Shared internal logic to ensure data integrity for catalog updates. Verifies name length, positive pricing, non-negative stock quantities, and that essential foreign keys (category) are selected. | `void` |

---

## 4. OrderService
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `placeOrder(int userId, String fullName, String email, String phone, String address, String paymentMethod, String discountCode)` | The core checkout transaction. Validates shipping metadata, checks real-time inventory against cart quantities to prevent race conditions, calculates final totals (with discounts), persists the `Order` and `OrderItems`, deducts the physical stock, increments discount usage, and completely clears the cart. | `int` |
| `cancelOrder(int orderId, int userId, String role)` | Processes an order cancellation. Validates RBAC to ensure customers only cancel their own orders. Ensures the order is only in 'placed' or 'confirmed' status. Crucially, iterates through all `OrderItems` to restore the physical stock quantities back into the live inventory. | `void` |
| `advanceOrderStatus(int orderId, String newStatus, String trackingNumber)` | Moves an order through the fulfillment pipeline. Enforces a strict sequential transition based on `STATUS_FLOW` (placed → confirmed → packed → shipped → delivered), preventing skipped steps. Optionally assigns courier tracking. | `void` |

---

## 5. PenaltyService
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `issuePenalty(int userId, Integer orderId, String reason, double amount)` | Validates inputs (ensuring a reason is provided and the financial amount is strictly positive) before constructing and persisting a new "unpaid" `Penalty` against a customer. | `void` |

---

## 6. ReportService
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getDashboardStats()` | Aggregates diverse metrics across multiple DAOs into a single unstructured `Map` payload for the Admin and Staff dashboard visualizations. Collects revenue, order counts, status distributions, low stock warnings, unread messages, and outstanding penalty debts. | `Map<String, Object>` |
