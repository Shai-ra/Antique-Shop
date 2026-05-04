# Controller Classes: Strict Method Descriptions

This document provides a strictly detailed breakdown of the request-handling methods and internal helper methods for all Jakarta Servlet controllers within the `controller` package.

---

## 1. AboutController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Intercepts HTTP GET requests to the `/about` endpoint and forwards the user to the public "About Us" JSP view. | `void` |

---

## 2. AdminController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Handles all administrative HTTP GET requests (e.g., `/admin/users`, `/admin/reports`). Routes the request based on the path, fetches required data from DAOs/Services, and forwards to the corresponding admin JSP view. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Centralized handler for administrative HTTP POST actions, such as toggling user statuses or changing roles. Dispatches complex POST requests to specific helper methods. | `void` |
| `handleCategoryPost(HttpServletRequest request, HttpServletResponse response, String path)` | Helper method to process additions, updates, or deletions of `Category` entities from the catalog management UI. Includes validation logic to prevent deleting categories with active items. | `void` |
| `handleEraPost(HttpServletRequest request, HttpServletResponse response, String path)` | Helper method to process additions, updates, or deletions of historical `Era` records. | `void` |
| `handleDiscountPost(HttpServletRequest request, HttpServletResponse response, String path)` | Helper method for managing promotional `Discount` campaigns. Parses expiration dates and usage limits before saving to the database. | `void` |
| `handlePenaltyPost(HttpServletRequest request, HttpServletResponse response, String path)` | Processes the issuance or status updates (e.g., paid, forgiven) of customer `Penalty` records. | `void` |

---

## 3. CartController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Intercepts HTTP GET requests to the `/cart` path and invokes `showCart` to render the user's shopping cart. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Processes all cart-related form submissions, including adding items, removing items, updating quantities, and applying discount codes. Uses session flashing to confirm actions. | `void` |
| `showCart(HttpServletRequest request, HttpServletResponse response)` | Internal helper method that retrieves the user's current cart items and calculates dynamic subtotal and discount totals before forwarding to the cart JSP view. | `void` |

---

## 4. CheckoutController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Handles HTTP GET requests to `/checkout`. Validates that the cart is not empty, calculates final totals, pre-fills user profile data, and renders the checkout form. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Processes the final order submission. Invokes the `OrderService` to process the transaction, clear the cart, and securely redirect the user to the generated order detail page. | `void` |

---

## 5. ContactController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Handles HTTP GET requests to `/contact` and serves the public contact form JSP view. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Processes submitted contact messages. Validates the email and message body, persists the `ContactMessage` to the database, and flashes a success response. | `void` |

---

## 6. CustomerController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Handles HTTP GET routing for the customer portal (e.g., `/customer/dashboard`, `/customer/orders`). Fetches user-specific orders, wishlists, and profile data to populate the views. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Processes customer actions like updating profile details, changing passwords, canceling pending orders, and paying penalties. | `void` |

---

## 7. ForgotPasswordController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Displays the "Forgot Password" account recovery form to unauthenticated users. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Verifies the provided email and phone number against the database. If matched, updates the user's password with a new BCrypt hash. | `void` |

---

## 8. HomeController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Intercepts requests to the root `/home` page. Fetches featured catalog items, recent additions, categories, and eras to populate the storefront landing page. | `void` |

---

## 9. ItemController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Extracts the requested item ID from the URL path, retrieves full metadata and related items, checks the user's wishlist status, and renders the detailed item view. | `void` |
| `extractItemId(HttpServletRequest request)` | Helper method that uses regex matching on the request URL path to safely extract the target item's numerical ID. | `int` |

---

## 10. LoginController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Displays the standard authentication login form. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Authenticates the user credentials via `AuthService`. Upon success, establishes the HTTP session, loads the cart count, and redirects based on RBAC roles (Admin, Staff, or Customer). | `void` |

---

## 11. LogoutController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Intercepts HTTP GET requests to `/logout`, forcefully invalidates the active HTTP session, and safely redirects the user to the public homepage. | `void` |

---

## 12. RegisterController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Serves the customer account registration form view. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Captures the new user's form submission. Uses `AuthService` to validate passwords, check email uniqueness, hash the credentials, and create the database record. | `void` |

---

## 13. ShopController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Drives the primary public catalog interface. Extracts complex URL parameters (pagination, price range, condition, categories, era) to construct filtered queries and returns the paginated shop view. | `void` |

---

## 14. StaffController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doGet(HttpServletRequest request, HttpServletResponse response)` | Routes all HTTP GET requests within the `/staff/*` namespace. Retrieves low-stock alerts, handles inventory searches, and loads dynamic data for the catalog management forms. | `void` |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Handles HTTP POST submissions from staff, primarily focusing on creating/updating/archiving items and advancing fulfillment statuses of customer orders. | `void` |
| `loadCatalogFormData(HttpServletRequest request)` | Internal helper that loads the master list of `Categories` and `Eras` required to populate `<select>` dropdown menus in item management forms. | `void` |
| `readItem(HttpServletRequest request)` | Helper method that safely parses over a dozen HTTP `multipart/form-data` parameters into a structured `Item` model object. | `Item` |
| `saveImages(HttpServletRequest request, int itemId)` | Internal helper that processes uploaded image files (using the `Part` API), saves them to the server's file system, and inserts the corresponding `ItemImage` database records. | `void` |

---

## 15. WishlistController
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doPost(HttpServletRequest request, HttpServletResponse response)` | Processes all actions related to the user's wishlist via URL path parsing (e.g., `/wishlist/add`, `/wishlist/remove`, `/wishlist/move-to-cart`). Uses the referer header to redirect users back to where they originated. | `void` |
