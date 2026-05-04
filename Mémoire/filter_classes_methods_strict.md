# Filter Classes: Strict Method Descriptions

This document provides a strictly detailed breakdown of every method for all Jakarta Servlet filters within the `filter` package. These classes act as the security perimeter, intercepting HTTP requests before they reach the controllers to enforce authentication and role-based access control (RBAC).

---

## 1. AuthFilter
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `init(FilterConfig filterConfig)` | Lifecycle method called by the servlet container (Tomcat) during filter instantiation. Currently holds no custom initialization logic. | `void` |
| `doFilter(ServletRequest request, ServletResponse response, FilterChain chain)` | Intercepts all incoming HTTP requests (`/*`). Verifies if the requested path is public. If not, it checks the HTTP session for a valid `loggedUser` attribute. Unauthenticated requests are redirected to `/login`; authenticated ones proceed down the chain. | `void` |
| `isPublic(String path)` | Internal helper method that evaluates the incoming URI path against a hardcoded whitelist of public routes (e.g., `/home`, `/shop`, `/assets/`, `/login`) that do not require an active user session. | `boolean` |
| `destroy()` | Lifecycle method called by the container when the filter is being taken out of service. Used for cleanup, though currently empty. | `void` |

---

## 2. RoleFilter
### Method Description Table:
| Method Signature | Method Description | Return Type |
| :--- | :--- | :--- |
| `init(FilterConfig filterConfig)` | Lifecycle method called by the servlet container during filter instantiation. Currently holds no custom initialization logic. | `void` |
| `doFilter(ServletRequest request, ServletResponse response, FilterChain chain)` | Intercepts requests explicitly targeting protected namespaces (`/staff/*` and `/admin/*`). Evaluates the `role` property of the `loggedUser` stored in the session. Prevents customers from accessing staff areas and prevents staff from accessing admin areas, redirecting violators to a `403 Forbidden` error page. | `void` |
| `destroy()` | Lifecycle method called by the container when the filter is being taken out of service. Used for cleanup, though currently empty. | `void` |
