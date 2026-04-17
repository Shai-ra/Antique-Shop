<%@ page import="java.util.List,model.Order,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "My Orders"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>
<section class="section">
    <p class="eyebrow">Order History</p>
    <h1>My Orders</h1>
    <table class="data-table">
        <thead><tr><th>Order</th><th>Date</th><th>Items</th><th>Total</th><th>Status</th><th>Payment</th><th></th></tr></thead>
        <tbody>
        <% if (orders != null) { for (Order order : orders) { %>
            <tr>
                <td>#<%= order.getOrderId() %></td>
                <td><%= order.getPlacedAt() %></td>
                <td><%= order.getItemCount() %></td>
                <td><%= CurrencyUtil.format(order.getTotalAmount()) %></td>
                <td><span class="status <%= order.getOrderStatus() %>"><%= order.getOrderStatus() %></span></td>
                <td><span class="status <%= order.getPaymentStatus() %>"><%= order.getPaymentStatus() %></span></td>
                <td><a class="btn ghost" href="<%= request.getContextPath() %>/customer/order-detail?id=<%= order.getOrderId() %>">View</a></td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
