<%@ page import="java.util.Map,java.util.List,model.Order,model.Item,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Admin Dashboard"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    Map stats = (Map) request.getAttribute("stats");
    List<Order> recentOrders = (List<Order>) request.getAttribute("recentOrders");
%>
<section class="section">
    <p class="eyebrow">Administrative Control</p>
    <h1>Admin Dashboard</h1>
    <div class="dashboard-grid">
        <div class="stat-card"><span class="meta">Revenue</span><strong><%= stats == null ? "NPR 0" : CurrencyUtil.format((Double) stats.get("totalRevenue")) %></strong></div>
        <div class="stat-card"><span class="meta">Orders</span><strong><%= stats == null ? 0 : stats.get("totalOrders") %></strong></div>
        <div class="stat-card"><span class="meta">Customers</span><strong><%= stats == null ? 0 : stats.get("totalCustomers") %></strong></div>
        <div class="stat-card"><span class="meta">Penalties Due</span><strong><%= stats == null ? "NPR 0" : CurrencyUtil.format((Double) stats.get("outstandingPenalties")) %></strong></div>
    </div>
    <div class="inline-actions" style="margin-top:24px">
        <a class="btn primary" href="<%= request.getContextPath() %>/admin/users">Users</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/admin/categories">Categories</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/admin/eras">Eras</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/admin/discounts">Discounts</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/admin/penalties">Penalties</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/admin/messages">Messages</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/admin/reports">Reports</a>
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
