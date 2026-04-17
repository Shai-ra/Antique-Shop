package service;

import dao.CartDAO;
import dao.DiscountDAO;
import dao.ItemDAO;
import dao.OrderDAO;
import java.util.Arrays;
import java.util.List;
import model.CartItem;
import model.Discount;
import model.Item;
import model.Order;
import model.OrderItem;
import util.ValidationUtil;

public class OrderService {
    private static final List<String> STATUS_FLOW = Arrays.asList("placed", "confirmed", "packed", "shipped", "delivered");
    private final CartDAO cartDAO = new CartDAO();
    private final ItemDAO itemDAO = new ItemDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    private final DiscountDAO discountDAO = new DiscountDAO();
    private final CartService cartService = new CartService();

    public int placeOrder(int userId, String fullName, String email, String phone,
                          String address, String paymentMethod, String discountCode) throws Exception {
        if (!ValidationUtil.isValidName(fullName)) {
            throw new Exception("Full name must contain only letters.");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            throw new Exception("Enter a valid email address.");
        }
        if (!ValidationUtil.isValidPhone(phone)) {
            throw new Exception("Phone must be 10 digits.");
        }
        if (!ValidationUtil.isNotEmpty(address) || address.trim().length() < 10) {
            throw new Exception("Please enter a complete shipping address.");
        }

        List<CartItem> items = cartDAO.getCartItems(userId);
        if (items.isEmpty()) {
            throw new Exception("Cart is empty.");
        }
        for (CartItem cartItem : items) {
            Item item = itemDAO.getItemById(cartItem.getItemId());
            if (item == null || item.getStockQty() < cartItem.getQuantity()) {
                throw new Exception(cartItem.getItemName() + " is no longer available in the requested quantity.");
            }
        }

        CartService.CartTotals totals = cartService.calculateTotals(userId, discountCode);
        Discount discount = totals.getDiscount();

        Order order = new Order();
        order.setUserId(userId);
        order.setDiscountId(discount == null ? null : discount.getDiscountId());
        order.setFullName(fullName.trim());
        order.setEmail(email.trim().toLowerCase());
        order.setPhone(phone.trim());
        order.setShippingAddress(address.trim());
        order.setSubtotal(totals.getSubtotal());
        order.setDiscountAmount(totals.getDiscountAmount());
        order.setShippingFee(totals.getShippingFee());
        order.setTotalAmount(totals.getTotal());
        order.setPaymentMethod(paymentMethod == null ? "cod" : paymentMethod);
        order.setPaymentStatus("pending");
        order.setOrderStatus("placed");
        int orderId = orderDAO.insertOrder(order);
        orderDAO.insertOrderItems(orderId, items);
        for (CartItem cartItem : items) {
            itemDAO.decrementStock(cartItem.getItemId(), cartItem.getQuantity());
        }
        if (discount != null) {
            discountDAO.incrementUsesCount(discount.getDiscountId());
        }
        cartDAO.clearCart(userId);
        return orderId;
    }

    public void cancelOrder(int orderId, int userId, String role) throws Exception {
        Order order = orderDAO.getOrderById(orderId);
        if (order == null) {
            throw new Exception("Order not found.");
        }
        if ("customer".equals(role) && order.getUserId() != userId) {
            throw new Exception("You can only cancel your own orders.");
        }
        if (!"placed".equals(order.getOrderStatus()) && !"confirmed".equals(order.getOrderStatus())) {
            throw new Exception("Order cannot be cancelled now.");
        }
        for (OrderItem item : order.getItems()) {
            Item current = itemDAO.getItemById(item.getItemId());
            int restored = (current == null ? 0 : current.getStockQty()) + item.getQuantity();
            itemDAO.updateStock(item.getItemId(), restored);
        }
        orderDAO.updateOrderStatus(orderId, "cancelled");
    }

    public void advanceOrderStatus(int orderId, String newStatus, String trackingNumber) throws Exception {
        Order order = orderDAO.getOrderById(orderId);
        if (order == null) {
            throw new Exception("Order not found.");
        }
        int currentIndex = STATUS_FLOW.indexOf(order.getOrderStatus());
        int nextIndex = STATUS_FLOW.indexOf(newStatus);
        if (currentIndex < 0 || nextIndex != currentIndex + 1) {
            throw new Exception("Status must move forward one step at a time.");
        }
        orderDAO.updateOrderStatus(orderId, newStatus);
        if (ValidationUtil.isNotEmpty(trackingNumber)) {
            orderDAO.updateTrackingNumber(orderId, trackingNumber.trim());
        }
    }
}
