# Model Classes: Main Methods Description

This document provides a breakdown of the main methods for all domain models used in the system, following the established format from the system documentation.

---

## 1. User Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `User()` | Default constructor for initializing an empty User instance. | `void` |
| `getRole()` | Accessor for the user's permission level. | `String` |
| `isActive()` | Accessibility check for the account status. | `boolean` |
| `getFailedAttempts()` | Retrieves the count of failed login attempts for security. | `int` |
| `getLockedUntil()` | Retrieves the timestamp until which the account is locked. | `Timestamp` |

---

## 2. Item Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Item()` | Constructor for creating a new inventory object. | `void` |
| `getPrice()` | Returns the monetary value of the item. | `double` |
| `getStockQty()` | Retrieves the currently available stock quantity. | `int` |
| `getImages()` | Returns the list of associated image URLs. | `List<ItemImage>` |
| `isActive()` | Checks if the item is currently active and available in the catalog. | `boolean` |

---

## 3. Category Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Category()` | Default constructor for initializing an empty Category instance. | `void` |
| `getName()` | Returns the category display label. | `String` |
| `getItemCount()` | Retrieves the total number of items belonging to this category. | `int` |
| `getDisplayOrder()` | Returns the priority for UI sorting. | `int` |

---

## 4. Era Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Era()` | Default constructor for initializing an empty Era instance. | `void` |
| `getName()` | Returns the era name (e.g., Victorian). | `String` |
| `getPeriod()` | Retrieves the specific time period or date range. | `String` |

---

## 5. Order Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Order()` | Default constructor for initializing an empty Order instance. | `void` |
| `getTotalAmount()` | Returns final cost including shipping and discounts. | `double` |
| `getOrderStatus()` | Retrieves the current fulfillment stage of the order. | `String` |
| `getItems()` | Retrieves the collection of specific items purchased in this order. | `List<OrderItem>` |

---

## 6. OrderItem Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `OrderItem()` | Default constructor for initializing an empty OrderItem instance. | `void` |
| `getPriceAtOrder()` | Retrieves the historical price at the moment of purchase. | `double` |
| `getSubtotal()` | Calculates the total cost for this specific item (`quantity * priceAtOrder`). | `double` |

---

## 7. CartItem Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `CartItem()` | Default constructor for initializing an empty CartItem instance. | `void` |
| `getPriceAtAdd()` | Retrieves the item price at the moment it was added to the cart. | `double` |
| `getSubtotal()` | Calculates the total cost for this cart item (`quantity * priceAtAdd`). | `double` |

---

## 8. Discount Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Discount()` | Default constructor for initializing an empty Discount instance. | `void` |
| `getCode()` | Retrieves the promotional code string used by customers. | `String` |
| `getDiscountValue()` | Returns the monetary amount or percentage of the discount. | `double` |
| `isActive()` | Checks if the promotional campaign is currently active. | `boolean` |

---

## 9. Penalty Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Penalty()` | Default constructor for initializing an empty Penalty instance. | `void` |
| `getAmount()` | Retrieves the financial value of the levied fine. | `double` |
| `getStatus()` | Returns the current resolution state of the penalty (e.g., unpaid, paid). | `String` |

---

## 10. Wishlist Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `Wishlist()` | Default constructor for initializing an empty Wishlist instance. | `void` |
| `getItemId()` | Retrieves the unique identifier of the saved item. | `int` |
| `isInStock()` | Checks if the saved item is currently available for purchase. | `boolean` |

---

## 11. ItemImage Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `ItemImage()` | Default constructor for initializing an empty ItemImage instance. | `void` |
| `getImageUrl()` | Retrieves the file path or web address of the image asset. | `String` |
| `isPrimary()` | Checks whether this image is the main display picture for the item. | `boolean` |

---

## 12. ContactMessage Class
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `ContactMessage()` | Default constructor for initializing an empty ContactMessage instance. | `void` |
| `getMessage()` | Retrieves the core text content of the customer's inquiry. | `String` |
| `isRead()` | Indicates whether the message has been reviewed by staff. | `boolean` |
