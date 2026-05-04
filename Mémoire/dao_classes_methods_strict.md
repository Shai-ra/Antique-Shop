# DAO Classes: Strict Method Descriptions

This document provides a strictly detailed breakdown of every method for all Data Access Objects (DAOs) within the `dao` package. These classes act as the persistence layer, abstracting SQL complexity and mapping result sets to model objects.

---

## 1. CartDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getOrCreateCart(int userId)` | Checks if a cart exists for the user; if not, creates a new record and returns the ID. | `int` |
| `getCartItems(int userId)` | Retrieves all items currently placed in the customer's shopping cart, joined with current catalog prices. | `List<CartItem>` |
| `addToCart(int cartId, int itemId, double price)` | Inserts a new item into the cart or increments its quantity if it already exists (upsert). | `void` |
| `updateQuantity(int cartId, int itemId, int quantity)` | Updates the specific numerical quantity of an item within the cart. | `void` |
| `removeFromCart(int cartId, int itemId)` | Deletes a specific item entry from the user's shopping cart. | `void` |
| `clearCart(int userId)` | Empties the user's cart completely, typically called post-checkout. | `void` |
| `getCartItemCount(int userId)` | Aggregates and returns the total sum of item quantities within the cart for the UI badge. | `int` |
| `getCartSubtotal(int userId)` | Calculates the monetary subtotal for all items in the cart based on their historical add prices. | `double` |

---

## 2. CategoryDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getAllCategories()` | Retrieves all item categories from the database, ordered by their display priority. | `List<Category>` |
| `getCategoryById(int id)` | Fetches a single specific `Category` object based on its primary key. | `Category` |
| `insertCategory(Category category)` | Persists a new category record to the database schema. | `void` |
| `updateCategory(Category category)` | Updates the properties (name, description, etc.) of an existing category. | `void` |
| `deleteCategory(int id)` | Removes a category record from the database. | `void` |
| `getItemCountByCategory(int categoryId)` | Returns the total count of active items linked to a specific category. | `int` |

---

## 3. ContactDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `insertMessage(ContactMessage message)` | Persists a new customer inquiry submitted via the public contact form. | `void` |
| `getAllMessages(boolean unreadOnly)` | Retrieves a list of contact messages, optionally filtering for only unread inquiries. | `List<ContactMessage>` |
| `markAsRead(int messageId)` | Updates the status of a specific message to indicate staff has reviewed it. | `void` |
| `getUnreadCount()` | Retrieves the total count of pending, unread messages for the admin dashboard badge. | `int` |

---

## 4. DiscountDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getDiscountByCode(String code)` | Searches and retrieves a promotional campaign matching the user-submitted string. | `Discount` |
| `getAllDiscounts()` | Retrieves a comprehensive list of all promotional campaigns. | `List<Discount>` |
| `insertDiscount(Discount discount)` | Persists a newly created discount campaign to the database. | `void` |
| `updateDiscount(Discount discount)` | Modifies the parameters of an existing discount campaign. | `void` |
| `deleteDiscount(int id)` | Removes a discount campaign from the database. | `void` |
| `incrementUsesCount(int discountId)` | Atomically increments the usage counter when a customer successfully checks out with the discount. | `void` |

---

## 5. EraDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getAllEras()` | Retrieves all historical eras available in the database system. | `List<Era>` |
| `getEraById(int id)` | Fetches a specific `Era` object mapping to the requested primary key. | `Era` |
| `insertEra(Era era)` | Persists a newly created historical era record. | `void` |
| `updateEra(Era era)` | Modifies the name, period, or description of an existing era. | `void` |
| `deleteEra(int id)` | Deletes a historical era record from the database. | `void` |

---

## 6. ItemDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `insertItem(Item item)` | Inserts a new antique item into the catalog and returns the generated primary key. | `int` |
| `updateItem(Item item)` | Modifies the properties of an existing item in the catalog. | `void` |
| `getItemById(int id)` | Fetches a fully populated `Item` entity, including joined category and era names. | `Item` |
| `getFeaturedItems(int limit)` | Retrieves a specific number of items marked as "featured" for the homepage. | `List<Item>` |
| `getRecentItems(int limit)` | Retrieves the most recently added items based on creation timestamp. | `List<Item>` |
| `getAllItems(int limit, int offset)` | Fetches a paginated list of all inventory items, regardless of status. | `List<Item>` |
| `getLowStockItems(int threshold)` | Identifies items whose inventory levels have fallen below a specified minimum threshold. | `List<Item>` |
| `searchItems(String keyword, int limit, int offset)` | Executes a wildcard text search against item names and descriptions. | `List<Item>` |
| `getItemsByCategory(int categoryId, int limit)` | Retrieves active catalog items grouped by a specific category. | `List<Item>` |
| `getTotalActiveItemCount()` | Returns the global total of available, active catalog items. | `int` |
| `updateStock(int itemId, int newQty)` | Directly sets the inventory stock quantity for an item. | `void` |
| `decrementStock(int itemId, int quantity)` | Atomically deducts from inventory to prevent race conditions during checkout. | `void` |
| `deleteItem(int itemId)` | Permanently removes an item from the catalog (or archives it logically). | `void` |
| `mapItem(ResultSet rs)` | Internal helper to map a SQL `ResultSet` row into a structured `Item` POJO. | `Item` |

---

## 7. ItemImageDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `insertImage(ItemImage image)` | Persists a new image record linking a file path to an inventory item. | `void` |
| `getImagesByItem(int itemId)` | Retrieves all images associated with a specific item, ordered by display priority. | `List<ItemImage>` |
| `deleteImage(int imageId)` | Deletes a specific image record from the database. | `void` |
| `setPrimaryImage(int imageId, int itemId)` | Updates a specific image to be the primary thumbnail and resets others for the item. | `void` |

---

## 8. OrderDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `insertOrder(Order order)` | Persists a new customer order and returns its generated primary key ID. | `int` |
| `insertOrderItems(int orderId, List<CartItem> items)` | Batch inserts the lines of an order using cart items to freeze historical prices. | `void` |
| `getOrderById(int orderId)` | Fetches a full `Order` entity along with all associated `OrderItem` details. | `Order` |
| `getOrdersByUser(int userId)` | Retrieves the complete order history for a specific customer. | `List<Order>` |
| `getAllOrders(String statusFilter, int limit, int offset)` | Retrieves a paginated list of orders across the system, optionally filtered by status. | `List<Order>` |
| `getRecentOrders(int limit)` | Fetches the most recent global orders for the staff/admin dashboard. | `List<Order>` |
| `updateOrderStatus(int orderId, String status)` | Updates the logistical fulfillment status of an order. | `void` |
| `updatePaymentStatus(int orderId, String status)` | Updates the financial transaction status of an order. | `void` |
| `updateTrackingNumber(int orderId, String tracking)` | Associates a courier tracking string with a shipped order. | `void` |
| `getOrderItems(int orderId)` | Retrieves only the granular line items for a given order ID. | `List<OrderItem>` |
| `getTotalRevenue()` | Calculates the global sum of all finalized order amounts for reporting. | `double` |
| `getTotalOrderCount()` | Retrieves the total count of placed orders within the system. | `int` |
| `getOrderCountByStatus()` | Aggregates the volume of orders grouped by their current fulfillment state. | `Map<String, Integer>` |

---

## 9. PenaltyDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `insertPenalty(Penalty penalty)` | Records a new behavioral infraction/fine against a customer. | `void` |
| `getAllPenalties()` | Retrieves a list of all penalties issued within the system. | `List<Penalty>` |
| `getPenaltiesByUser(int userId)` | Retrieves the specific history of penalties levied against a particular user. | `List<Penalty>` |
| `updateStatus(int penaltyId, String status)` | Changes the state of a penalty (e.g., from Unpaid to Paid). | `void` |
| `getOutstandingTotal()` | Calculates the total sum of all unpaid penalty fees across the system. | `double` |

---

## 10. UserDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `getUserById(int id)` | Fetches a specific user record mapping to the primary key. | `User` |
| `getUserByEmail(String email)` | Searches and retrieves a user account matching the exact email string. | `User` |
| `getUserByPhone(String phone)` | Searches and retrieves a user account matching the phone string. | `User` |
| `insertUser(User user)` | Persists a new account registration and returns the generated user ID. | `int` |
| `updateProfile(int userId, String fullName, String phone, String address)` | Modifies the personal contact information for an existing account. | `void` |
| `updatePassword(int userId, String hashedPassword)` | Overwrites an account's password with a new BCrypt hash. | `void` |
| `incrementFailedAttempts(int userId)` | Atomically increments the consecutive failed login tracker for security lockouts. | `void` |
| `resetFailedAttempts(int userId)` | Clears the failed login tracker following a successful authentication. | `void` |
| `lockAccount(int userId, Timestamp until)` | Applies a temporary temporal ban to an account due to security triggers. | `void` |
| `setActiveStatus(int userId, boolean active)` | Administratively toggles the global login capability of an account. | `void` |
| `updateRole(int userId, String role)` | Administratively changes the access control level (RBAC) of an account. | `void` |
| `searchUsers(String keyword)` | Executes a text search against user names, emails, and phone numbers. | `List<User>` |
| `getAllUsers()` | Retrieves a comprehensive list of all registered system accounts. | `List<User>` |
| `getCustomers()` | Retrieves a filtered list containing only accounts with the 'customer' role. | `List<User>` |
| `getTotalCustomerCount()` | Calculates the total number of registered customer accounts. | `int` |

---

## 11. WishlistDAO
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `addToWishlist(int userId, int itemId)` | Inserts a new record linking a customer to a saved catalog item. | `void` |
| `removeFromWishlist(int userId, int itemId)` | Deletes a specific wishlist entry for a customer. | `void` |
| `isInWishlist(int userId, int itemId)` | Evaluates if a specific catalog item has already been saved by the customer. | `boolean` |
| `getWishlistCount(int userId)` | Retrieves the total quantity of items currently saved by a customer. | `int` |
| `getWishlistByUser(int userId)` | Retrieves the complete wishlist entity list, populated with live catalog prices. | `List<Wishlist>` |
