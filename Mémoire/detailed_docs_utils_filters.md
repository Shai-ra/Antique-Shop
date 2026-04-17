# Detailed Class Descriptions: Utilities & Filters

This document providing a comprehensive breakdown of the utility classes and security filters used in the **Parfum d’Hier** project. Each class is documented with its purpose, attribute significance, method descriptions, and core source code.

---

## 1. AuthFilter Class

### Class Box
```mermaid
classDiagram
    class AuthFilter {
        +doFilter(req, resp, chain)
    }
```

**Purpose:** The `AuthFilter` is a security interceptor that ensures only authenticated users can access protected system resources (such as the customer dashboard or checkout pages).

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `doFilter(...)` | Checks if a valid user session exists. If not, it redirects the request to the login page. | `void` |

---

## 2. ValidationUtil Class

### Class Box
```mermaid
classDiagram
    class ValidationUtil {
        +isValidEmail(String) boolean
        +isValidPhone(String) boolean
        +isValidPassword(String) boolean
        +isNotEmpty(String) boolean
    }
```

**Purpose:** Provides centralized, reusable logic for validating user input across the application, using Regular Expressions for strict data integrity.

### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `isValidEmail(String)` | Validates email syntax using a standard RFC 5322 regex. | `boolean` |

---

## 3. PasswordUtil Class

**Purpose:** Handles secure password management by providing MD5 hashing and verification logic.

---

## 4. RequestUtil Class

**Purpose:** A helper class for extracting information from `HttpServletRequest`, such as current session user or normalized URL paths.

---

## 5. CurrencyUtil Class

**Purpose:** Formats numeric values into the local currency string format for display on the front-end.

---

## 6. FileUploadUtil Class

**Purpose:** Manages the physical storage of uploaded antique images on the server's filesystem.
