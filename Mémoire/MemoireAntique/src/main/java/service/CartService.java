package service;

import dao.CartDAO;
import dao.DiscountDAO;
import dao.ItemDAO;
import java.sql.Timestamp;
import java.util.List;
import model.CartItem;
import model.Discount;
import model.Item;
import util.CurrencyUtil;

public class CartService {
    private final CartDAO cartDAO = new CartDAO();
    private final ItemDAO itemDAO = new ItemDAO();
    private final DiscountDAO discountDAO = new DiscountDAO();

    public void addToCart(int userId, int itemId, int quantity) throws Exception {
        Item item = itemDAO.getItemById(itemId);
        if (item == null || !item.isActive() || item.getStockQty() < 1) {
            throw new Exception("Item is not available.");
        }
        int cartId = cartDAO.getOrCreateCart(userId);
        int currentInCart = 0;
        for (CartItem cartItem : cartDAO.getCartItems(userId)) {
            if (cartItem.getItemId() == itemId) {
                currentInCart = cartItem.getQuantity();
                break;
            }
        }
        if (currentInCart + quantity > item.getStockQty()) {
            throw new Exception("Insufficient stock available");
        }
        for (int i = 0; i < quantity; i++) {
            cartDAO.addToCart(cartId, itemId, item.getPrice());
        }
    }

    public void removeFromCart(int userId, int itemId) throws Exception {
        int cartId = cartDAO.getOrCreateCart(userId);
        cartDAO.removeFromCart(cartId, itemId);
    }

    public void updateQuantity(int userId, int itemId, int quantity) throws Exception {
        if (quantity <= 0) {
            throw new Exception("Quantity must be at least 1.");
        }
        Item item = itemDAO.getItemById(itemId);
        if (item == null || quantity > item.getStockQty()) {
            throw new Exception("Insufficient stock available");
        }
        int cartId = cartDAO.getOrCreateCart(userId);
        cartDAO.updateQuantity(cartId, itemId, quantity);
    }

    public CartTotals calculateTotals(int userId, String discountCode) throws Exception {
        double subtotal = cartDAO.getCartSubtotal(userId);
        double discountAmount = 0.0;
        Discount discount = null;
        if (discountCode != null && !discountCode.trim().isEmpty()) {
            discount = discountDAO.getDiscountByCode(discountCode.trim().toUpperCase());
            validateDiscount(discount, subtotal);
            discountAmount = CurrencyUtil.discountAmount(subtotal, discount.getDiscountType(), discount.getDiscountValue());
        }
        double shipping = subtotal > 10000.0 || subtotal == 0.0 ? 0.0 : 500.0;
        return new CartTotals(subtotal, discountAmount, shipping, subtotal - discountAmount + shipping, discount);
    }

    public List<CartItem> getCartItems(int userId) throws Exception {
        return cartDAO.getCartItems(userId);
    }

    public void validateDiscount(Discount discount, double subtotal) throws Exception {
        if (discount == null || !discount.isActive()) {
            throw new Exception("Invalid discount code.");
        }
        Timestamp now = new Timestamp(System.currentTimeMillis());
        if (discount.getExpiresAt() != null && discount.getExpiresAt().before(now)) {
            throw new Exception("This discount code has expired.");
        }
        if (subtotal < discount.getMinOrderAmount()) {
            throw new Exception("Minimum order for this code is " + CurrencyUtil.format(discount.getMinOrderAmount()) + ".");
        }
        if (discount.getMaxUses() != null && discount.getUsesCount() >= discount.getMaxUses()) {
            throw new Exception("This discount code has reached its use limit.");
        }
    }

    public static class CartTotals {
        private final double subtotal;
        private final double discountAmount;
        private final double shippingFee;
        private final double total;
        private final Discount discount;

        public CartTotals(double subtotal, double discountAmount, double shippingFee, double total, Discount discount) {
            this.subtotal = subtotal;
            this.discountAmount = discountAmount;
            this.shippingFee = shippingFee;
            this.total = total;
            this.discount = discount;
        }

        public double getSubtotal() {
            return subtotal;
        }

        public double getDiscountAmount() {
            return discountAmount;
        }

        public double getShippingFee() {
            return shippingFee;
        }

        public double getTotal() {
            return total;
        }

        public Discount getDiscount() {
            return discount;
        }
    }
}
