<%@ page import="java.util.Map,java.util.List,model.Item,model.Order,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Staff Dashboard"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    Map stats = (Map) request.getAttribute("stats");
    List<Item> lowStock = stats == null ? null : (List<Item>) stats.get("lowStockItems");
    List<Order> recentOrders = (List<Order>) request.getAttribute("recentOrders");
%>
<section class="section">
    <p class="eyebrow">Curatorial Overview</p>
    <h1>Staff Dashboard</h1>
    <div class="dashboard-grid">
        <div class="stat-card"><span class="meta">Active Items</span><strong><%= stats == null ? 0 : stats.get("totalActiveItems") %></strong></div>
        <div class="stat-card"><span class="meta">Orders</span><strong><%= stats == null ? 0 : stats.get("totalOrders") %></strong></div>
        <div class="stat-card"><span class="meta">Revenue</span><strong><%= stats == null ? "NPR 0" : CurrencyUtil.format((Double) stats.get("totalRevenue")) %></strong></div>
        <div class="stat-card"><span class="meta">Low Stock</span><strong><%= lowStock == null ? 0 : lowStock.size() %></strong></div>
    </div>
    <div class="inline-actions" style="margin-top:24px">
        <a class="btn primary" href="<%= request.getContextPath() %>/staff/inventory">Manage Inventory</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/orders">Manage Orders</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/add-item">Acquire New Item</a>
    </div>
    <div class="panel" style="margin-top:28px">
        <h2>Recent Orders</h2>
        <table class="data-table">
            <thead><tr><th>Order</th><th>Customer</th><th>Total</th><th>Status</th></tr></thead>
            <tbody>
            <% if (recentOrders != null) { for (Order order : recentOrders) { %>
                <tr><td>#<%= order.getOrderId() %></td><td><%= order.getFullName() %></td><td><%= CurrencyUtil.format(order.getTotalAmount()) %></td><td><span class="status <%= order.getOrderStatus() %>"><%= order.getOrderStatus() %></span></td></tr>
            <% }} %>
            </tbody>
        </table>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
