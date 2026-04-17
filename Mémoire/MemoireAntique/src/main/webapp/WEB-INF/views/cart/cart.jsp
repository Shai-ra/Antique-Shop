<%@ page import="java.util.List,model.CartItem,service.CartService,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Cart"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
    CartService.CartTotals totals = (CartService.CartTotals) request.getAttribute("totals");
%>
<section class="cart-layout">
    <div class="panel">
        <p class="eyebrow">Acquisition Cart</p>
        <h1>Your Selected Pieces</h1>
        <% if (cartItems == null || cartItems.isEmpty()) { %>
            <p>Your cart is empty.</p>
            <a class="btn primary" href="<%= request.getContextPath() %>/shop">Continue Shopping</a>
        <% } else { %>
            <table class="data-table">
                <thead><tr><th>Item</th><th>Condition</th><th>Unit</th><th>Qty</th><th>Total</th><th></th></tr></thead>
                <tbody>
                <% for (CartItem item : cartItems) { %>
                    <tr>
                        <td>
                            <div class="inline-actions">
                                <img class="thumb" src="<%= item.getImageUrl() %>" alt="<%= item.getItemName() %>">
                                <span><%= item.getItemName() %></span>
                            </div>
                        </td>
                        <td><span class="condition <%= item.getConditionGrade() %>"><%= item.getConditionGrade() %></span></td>
                        <td><%= CurrencyUtil.format(item.getPriceAtAdd()) %></td>
                        <td>
                            <form method="post" action="<%= request.getContextPath() %>/cart/update">
                                <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                                <input class="qty-input" type="number" name="quantity" min="1" max="<%= item.getStockQty() %>" value="<%= item.getQuantity() %>">
                            </form>
                        </td>
                        <td><%= CurrencyUtil.format(item.getSubtotal()) %></td>
                        <td>
                            <form method="post" action="<%= request.getContextPath() %>/cart/remove">
                                <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                                <button class="btn danger" type="submit" data-confirm="Remove this item?">Remove</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        <% } %>
    </div>
    <aside class="summary-panel">
        <h2>Order Summary</h2>
        <form method="post" action="<%= request.getContextPath() %>/cart/apply-discount">
            <label>Discount Code</label>
            <input name="discountCode" value="<%= request.getAttribute("discountCode") == null ? "" : request.getAttribute("discountCode") %>" placeholder="WELCOME10">
            <button class="btn ghost" type="submit">Apply Discount</button>
        </form>
        <% if (totals != null) { %>
            <p>Subtotal <strong><%= CurrencyUtil.format(totals.getSubtotal()) %></strong></p>
            <p>Discount <strong>-<%= CurrencyUtil.format(totals.getDiscountAmount()) %></strong></p>
            <p>Shipping <strong><%= totals.getShippingFee() == 0 ? "FREE" : CurrencyUtil.format(totals.getShippingFee()) %></strong></p>
            <h3>Total <span class="price"><%= CurrencyUtil.format(totals.getTotal()) %></span></h3>
        <% } %>
        <div class="inline-actions">
            <a class="btn primary" href="<%= request.getContextPath() %>/checkout">Proceed to Checkout</a>
            <a class="btn ghost" href="<%= request.getContextPath() %>/shop">Continue Shopping</a>
        </div>
    </aside>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
