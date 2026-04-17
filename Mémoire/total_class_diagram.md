# Parfum d’Hier: Comprehensive Project Class Diagram

This diagram provides an exhaustive view of the entire **Parfum d’Hier** project, including all controllers, services, direct access objects (DAOs), and domain models.

## Mermaid Code

```mermaid
classDiagram
    %% ==========================================
    %% 1. MODEL LAYER (Data Entities)
    %% ==========================================
    class User {
        -int userId
        -String fullName
        -String email
        -String email
        -String role
        -boolean active
        +getUserId() int
        +getRole() String
    }
    class Item {
        -int itemId
        -int categoryId
        -Integer eraId
        -String name
        -double price
        -int stockQty
        -boolean active
    }
    class Category {
        -int categoryId
        -String name
        -String description
    }
    class Era {
        -int eraId
        -String name
        -String period
    }
    class Order {
        -int orderId
        -int userId
        -double totalAmount
        -String orderStatus
    }
    class OrderItem {
        -int orderItemId
        -int orderId
        -int itemId
        -int quantity
    }
    class CartItem {
        -int cartItemId
        -int userId
        -int itemId
        -int quantity
    }
    class Discount {
        -int discountId
        -String code
        -double discountValue
    }
    class Penalty {
        -int penaltyId
        -int userId
        -double amount
    }
    class Wishlist {
        -int userId
        -int itemId
    }
    class ItemImage {
        -int imageId
        -int itemId
        -String imageUrl
    }
    class ContactMessage {
        -int messageId
        -String email
        -String message
    }

    %% Relationships (Models)
    Item "*" --o "1" Category
    Item "*" --o "1" Era
    Item "1" *-- "*" ItemImage
    Order "1" *-- "*" OrderItem
    Order "*" --o "1" Discount
    User "1" -- "*" Order
    User "1" -- "*" CartItem
    User "1" -- "*" Wishlist
    User "1" -- "*" Penalty

    %% ==========================================
    %% 2. DAO LAYER (Data Access)
    %% ==========================================
    class DBConnection {
        +static getConnection() Connection
    }
    class UserDAO {
        +getUserByEmail(email) User
        +insertUser(User)
        +updateRole(userId, role)
    }
    class ItemDAO {
        +getItemById(id) Item
        +getFilteredItems(...) List
        +decrementStock(id, qty)
    }
    class CategoryDAO {
        +getAllCategories() List
        +insertCategory(Category)
    }
    class EraDAO {
        +getAllEras() List
    }
    class OrderDAO {
        +insertOrder(Order)
        +updateOrderStatus(id, status)
    }
    class CartDAO {
        +addItem(userId, itemId, qty)
        +getCartItems(userId) List
        +clearCart(userId)
    }
    class DiscountDAO {
        +getDiscountByCode(code) Discount
    }
    class PenaltyDAO {
        +insertPenalty(Penalty)
        +getAllPenalties() List
    }
    class WishlistDAO {
        +addToWishlist(userId, itemId)
    }
    class ItemImageDAO {
        +getImagesByItem(itemId) List
    }
    class ContactDAO {
        +insertMessage(ContactMessage)
        +markAsRead(id)
    }

    %% Relationships (DAO -> Model/DB)
    UserDAO ..> DBConnection
    ItemDAO ..> DBConnection
    OrderDAO ..> DBConnection
    UserDAO ..> User
    ItemDAO ..> Item
    OrderDAO ..> Order

    %% ==========================================
    %% 3. SERVICE LAYER (Business Logic)
    %% ==========================================
    class AuthService {
        +login(email, password) User
        +register(User)
    }
    class OrderService {
        +placeOrder(...) int
        +cancelOrder(id)
    }
    class ItemService {
        +search(query) List
    }
    class CartService {
        +calculateTotals(userId, code)
    }
    class PenaltyService {
        +issuePenalty(userId, ...)
    }
    class ReportService {
        +getDashboardStats() Map
    }

    %% Relationships (Service -> DAO)
    AuthService ..> UserDAO
    OrderService ..> OrderDAO
    OrderService ..> ItemDAO
    OrderService ..> CartDAO
    ItemService ..> ItemDAO
    PenaltyService ..> PenaltyDAO
    ReportService ..> OrderDAO

    %% ==========================================
    %% 4. CONTROLLER LAYER (Servlets)
    %% ==========================================
    class AdminController {
        +doGet()
        +doPost()
    }
    class StaffController {
        +doGet()
        +doPost()
    }
    class CustomerController {
        +doGet()
        +doPost()
    }
    class HomeController {
        +doGet()
    }
    class ShopController {
        +doGet()
    }
    class ItemController {
        +doGet()
    }
    class CartController {
        +doPost()
    }
    class CheckoutController {
        +doPost()
    }
    class OrderController {
        +doGet()
    }
    class WishlistController {
        +doPost()
    }
    class LoginController {
        +doPost()
    }
    class RegisterController {
        +doPost()
    }
    class LogoutController {
        +doGet()
    }
    class ForgotPasswordController {
        +doPost()
    }
    class ContactController {
        +doPost()
    }
    class AboutController {
        +doGet()
    }

    %% Relationships (Controller -> Service)
    AdminController ..> ReportService
    AdminController ..> PenaltyService
    StaffController ..> ItemService
    CustomerController ..> OrderService
    ShopController ..> ItemService
    CheckoutController ..> OrderService
    LoginController ..> AuthService
    RegisterController ..> AuthService

    %% ==========================================
    %% 5. FILTERS & UTILS
    %% ==========================================
    class AuthFilter {
        +doFilter()
    }
    class RoleFilter {
        +doFilter()
    }
    class ValidationUtil {
        +isValidEmail(email) bool
        +isValidPhone(phone) bool
    }

    AdminController ..> AuthFilter
    CustomerController ..> AuthFilter
    LoginController ..> ValidationUtil
```

> [!TIP]
> **Visualization Note:** This is an exhaustive diagram capturing approximately 50 classes. If viewing in Draw.io, you may need to zoom in and out to navigate the different layers. The diagram is organized logically by architectural layer to aid comprehension.
