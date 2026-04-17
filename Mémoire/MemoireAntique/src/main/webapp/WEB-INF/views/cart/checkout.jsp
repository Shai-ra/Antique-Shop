<%@ page import="java.util.List,model.CartItem,model.User,service.CartService,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Checkout"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
    CartService.CartTotals totals = (CartService.CartTotals) request.getAttribute("totals");
    User profile = (User) request.getAttribute("profile");
%>
<section class="cart-layout">
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/checkout">
        <div class="full">
            <p class="eyebrow">Secure Checkout</p>
            <h1>Shipping Details</h1>
        </div>
        <div class="full">
            <label>Full Name</label>
            <input name="fullName" value="<%= profile == null ? "" : profile.getFullName() %>" required>
        </div>
        <div>
            <label>Email</label>
            <input type="email" name="email" value="<%= profile == null ? "" : profile.getEmail() %>" required>
        </div>
        <div>
            <label>Phone</label>
            <input name="phone" value="<%= profile == null ? "" : profile.getPhone() %>" required>
        </div>
        <div class="full">
            <label>Shipping Address</label>
            <textarea name="address" required><%= profile == null || profile.getAddress() == null ? "" : profile.getAddress() %></textarea>
        </div>
        <div class="full">
            <label>Payment Method</label>
            <select name="paymentMethod">
                <option value="cod">Cash on Delivery</option>
                <option value="bank_transfer">Bank Transfer</option>
                <option value="card">Card</option>
            </select>
        </div>
        <div class="full inline-actions">
            <button class="btn primary" type="submit">Place Order</button>
            <a class="btn ghost" href="<%= request.getContextPath() %>/cart">Back to Cart</a>
        </div>
    </form>
    <aside class="summary-panel">
        <h2>Review Items</h2>
        <% if (cartItems != null) { for (CartItem item : cartItems) { %>
            <p><%= item.getItemName() %> × <%= item.getQuantity() %><br><span class="meta"><%= CurrencyUtil.format(item.getSubtotal()) %></span></p>
        <% }} %>
        <% if (totals != null) { %>
            <p>Subtotal <strong><%= CurrencyUtil.format(totals.getSubtotal()) %></strong></p>
            <p>Discount <strong>-<%= CurrencyUtil.format(totals.getDiscountAmount()) %></strong></p>
            <p>Shipping <strong><%= totals.getShippingFee() == 0 ? "FREE" : CurrencyUtil.format(totals.getShippingFee()) %></strong></p>
            <h3>Total <span class="price"><%= CurrencyUtil.format(totals.getTotal()) %></span></h3>
        <% } %>
        <p class="meta">Authentic Items · Secure Payment · Managed Returns</p>
    </aside>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
