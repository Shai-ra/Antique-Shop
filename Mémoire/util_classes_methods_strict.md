# Utility Classes: Strict Method Descriptions

This document provides a strictly detailed breakdown of every method for all helper classes within the `util` package. These classes contain stateless, static methods used globally across the application for formatting, validation, and request processing.

---

## 1. CurrencyUtil
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `format(double amount)` | Formats a raw numeric double into a standardized currency string, prefixing it with 'NPR ' and ensuring two decimal places (e.g., `NPR 1,500.00`). | `String` |
| `discountAmount(double subtotal, String type, double value)` | Calculates the absolute financial value of a discount based on its type. If `percent`, it computes `(subtotal * value) / 100`. If `fixed`, it caps the deduction at the subtotal to prevent negative totals. | `double` |

---

## 2. FileUploadUtil
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `saveImage(Part part, String uploadDir)` | Processes a Jakarta Servlet `Part` containing a multipart file upload. Validates the file size (max 5MB) and strictly checks the extension (`.jpg`, `.png`, `.webp`). Generates a randomized collision-resistant filename and writes the file to the local disk. Returns the relative URL path. | `String` |
| `getFileName(Part part)` | Internal helper that parses the complex `content-disposition` HTTP header from a multipart request to extract the original filename of the uploaded file. | `String` |

---

## 3. PasswordUtil
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `hash(String password)` | Computes the MD5 cryptographic hash of a raw plaintext password string and returns the hex-encoded result. Used during registration and password resets. | `String` |
| `verify(String raw, String hashed)` | Compares a raw plaintext password attempt against an existing stored hash by hashing the plaintext and performing a case-insensitive string equality check. | `boolean` |

---

## 4. RequestUtil
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `currentUser(HttpServletRequest request)` | Safely attempts to retrieve the currently authenticated `User` object from the active HTTP session without forcing the creation of a new session if one doesn't exist. | `User` |
| `isPost(HttpServletRequest request)` | Convenience helper that evaluates the HTTP verb of the current request to check if it is a `POST` submission. | `boolean` |
| `path(HttpServletRequest request)` | Safely extracts the trailing path information from the URL relative to the mapped servlet, defaulting to `/` if null. | `String` |
| `flash(HttpServletRequest request, String type, String message)` | Implements the flash messaging pattern by injecting a temporary status message (e.g., success, error) into the user's session for display on the subsequent page load. | `void` |

---

## 5. ValidationUtil
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `isNotEmpty(String value)` | Checks if a string is non-null and contains non-whitespace characters. | `boolean` |
| `isValidName(String value)` | Uses regex (`^[\p{L} .'-]{2,100}$`) to strictly validate that a name contains only letters, spaces, hyphens, and apostrophes, between 2 and 100 characters. | `boolean` |
| `isValidEmail(String value)` | Uses a standard regex to validate the structural integrity of an email address string. | `boolean` |
| `isValidPhone(String value)` | Strictly enforces that a phone number string consists of exactly 10 numeric digits. | `boolean` |
| `isValidPassword(String value)` | Enforces strong password constraints via regex: minimum 8 characters, at least one uppercase letter, one digit, and one special character (`@#$%!`). | `boolean` |
| `isPositiveDouble(String value)` | Safely attempts to parse a string into a double and verifies it is strictly greater than zero. Returns false on format exceptions. | `boolean` |
| `isNonNegativeInt(String value)` | Safely attempts to parse a string into an integer and verifies it is zero or greater. Returns false on format exceptions. | `boolean` |
| `parseInt(String value, int defaultValue)` | Gracefully attempts to parse a string into a primitive integer, returning the provided fallback default value if a format exception occurs. | `int` |
| `parseInteger(String value)` | Attempts to parse a string into an Integer object. Returns `null` instead of throwing an exception if the input is empty or invalid. | `Integer` |
| `parseDouble(String value, double defaultValue)` | Gracefully attempts to parse a string into a primitive double, returning the provided fallback default value if a format exception occurs. | `double` |
