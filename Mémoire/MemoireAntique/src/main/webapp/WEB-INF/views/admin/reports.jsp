<%@ page import="java.util.Map,java.util.List,model.Order,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Reports"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    Map stats = (Map) request.getAttribute("stats");
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>
<section class="section">
    <p class="eyebrow">Sales and Operations</p>
    <h1>Reports</h1>
    <div class="dashboard-grid">
        <div class="stat-card"><span class="meta">Revenue</span><strong><%= stats == null ? "NPR 0" : CurrencyUtil.format((Double) stats.get("totalRevenue")) %></strong></div>
        <div class="stat-card"><span class="meta">Orders</span><strong><%= stats == null ? 0 : stats.get("totalOrders") %></strong></div>
        <div class="stat-card"><span class="meta">Active Listings</span><strong><%= stats == null ? 0 : stats.get("totalActiveItems") %></strong></div>
        <div class="stat-card"><span class="meta">Unread Messages</span><strong><%= stats == null ? 0 : stats.get("unreadMessages") %></strong></div>
    </div>
    <div class="panel" style="margin-top:28px">
        <h2>Orders by Status</h2>
        <p><%= stats == null ? "{}" : stats.get("ordersByStatus") %></p>
    </div>
    <table class="data-table">
        <thead><tr><th>Order</th><th>Customer</th><th>Date</th><th>Total</th><th>Status</th></tr></thead>
        <tbody>
        <% if (orders != null) { for (Order order : orders) { %>
            <tr><td>#<%= order.getOrderId() %></td><td><%= order.getFullName() %></td><td><%= order.getPlacedAt() %></td><td><%= CurrencyUtil.format(order.getTotalAmount()) %></td><td><span class="status <%= order.getOrderStatus() %>"><%= order.getOrderStatus() %></span></td></tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
