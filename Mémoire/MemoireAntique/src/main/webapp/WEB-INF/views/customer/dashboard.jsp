<%@ page import="java.util.List,model.Order,model.Penalty,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Customer Dashboard"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    List<Penalty> penalties = (List<Penalty>) request.getAttribute("penalties");
    int wishlistCount = request.getAttribute("wishlistCount") == null ? 0 : (Integer) request.getAttribute("wishlistCount");
%>
<section class="section">
    <p class="eyebrow">Customer Portal</p>
    <h1>My Account</h1>
    <div class="dashboard-grid">
        <a href="<%= request.getContextPath() %>/customer/orders" class="stat-card"><span class="meta">Orders</span><strong><%= orders == null ? 0 : orders.size() %></strong></a>
        <a href="<%= request.getContextPath() %>/customer/wishlist" class="stat-card"><span class="meta">Wishlist</span><strong><%= wishlistCount %></strong></a>
        <a href="<%= request.getContextPath() %>/customer/penalties" class="stat-card"><span class="meta">Penalties</span><strong><%= penalties == null ? 0 : penalties.size() %></strong></a>
        <a href="<%= request.getContextPath() %>/customer/profile" class="stat-card"><span class="meta">Profile</span><strong>Active</strong></a>
    </div>
    <div class="inline-actions" style="margin-top:24px">
        <a class="btn ghost" href="<%= request.getContextPath() %>/customer/orders">Orders</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/customer/wishlist">Wishlist</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/customer/profile">Profile</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/customer/penalties">Penalties</a>
    </div>

    <div class="panel" style="margin-top:40px; text-align:center; padding:60px 20px">
        <p class="meta">Welcome to your collector's portal. Use the menu above to manage your orders, wishlist, and account details.</p>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
