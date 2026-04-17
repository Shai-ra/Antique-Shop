<%@ page import="model.Order,model.OrderItem,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Order Detail"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    Order order = (Order) request.getAttribute("order");
%>
<section class="section">
    <p class="eyebrow">Order #<%= order.getOrderId() %></p>
    <h1>Order Detail</h1>
    <div class="dashboard-grid">
        <div class="stat-card"><span class="meta">Status</span><strong><%= order.getOrderStatus() %></strong></div>
        <div class="stat-card"><span class="meta">Payment</span><strong><%= order.getPaymentStatus() %></strong></div>
        <div class="stat-card"><span class="meta">Total</span><strong><%= CurrencyUtil.format(order.getTotalAmount()) %></strong></div>
        <div class="stat-card"><span class="meta">Tracking</span><strong><%= order.getTrackingNumber() == null ? "Pending" : order.getTrackingNumber() %></strong></div>
    </div>
    <div class="panel" style="margin-top:24px">
        <h2>Items</h2>
        <table class="data-table">
            <thead><tr><th>Item</th><th>Qty</th><th>Unit</th><th>Subtotal</th></tr></thead>
            <tbody>
            <% for (OrderItem item : order.getItems()) { %>
                <tr>
                    <td><%= item.getItemName() %></td>
                    <td><%= item.getQuantity() %></td>
                    <td><%= CurrencyUtil.format(item.getPriceAtOrder()) %></td>
                    <td><%= CurrencyUtil.format(item.getSubtotal()) %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
        <h3>Shipping Info</h3>
        <p><%= order.getFullName() %><br><%= order.getPhone() %><br><%= order.getShippingAddress() %></p>
        <% if ("placed".equals(order.getOrderStatus()) || "confirmed".equals(order.getOrderStatus())) { %>
            <form method="post" action="<%= request.getContextPath() %>/customer/cancel">
                <input type="hidden" name="orderId" value="<%= order.getOrderId() %>">
                <button class="btn danger" type="submit" data-confirm="Cancel this order?">Cancel Order</button>
            </form>
        <% } %>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
