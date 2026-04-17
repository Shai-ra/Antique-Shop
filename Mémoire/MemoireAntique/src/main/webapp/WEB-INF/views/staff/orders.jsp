<%@ page import="java.util.List,model.Order,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Staff Orders"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>
<section class="section">
    <p class="eyebrow">Fulfilment</p>
    <h1>Order Status Management</h1>
    <div class="inline-actions">
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/orders">All</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/orders?status=placed">Placed</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/orders?status=confirmed">Confirmed</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/orders?status=packed">Packed</a>
        <a class="btn ghost" href="<%= request.getContextPath() %>/staff/orders?status=shipped">Shipped</a>
    </div>
    <table class="data-table">
        <thead><tr><th>Order</th><th>Customer</th><th>Total</th><th>Status</th><th>Tracking</th><th>Advance</th></tr></thead>
        <tbody>
        <% if (orders != null) { for (Order order : orders) { %>
            <tr>
                <td>#<%= order.getOrderId() %></td>
                <td><%= order.getFullName() %></td>
                <td><%= CurrencyUtil.format(order.getTotalAmount()) %></td>
                <td><span class="status <%= order.getOrderStatus() %>"><%= order.getOrderStatus() %></span></td>
                <td><%= order.getTrackingNumber() == null ? "" : order.getTrackingNumber() %></td>
                <td>
                    <% if (!"cancelled".equals(order.getOrderStatus()) && !"delivered".equals(order.getOrderStatus())) { %>
                    <form class="inline-actions" method="post" action="<%= request.getContextPath() %>/staff/order/update-status">
                        <input type="hidden" name="orderId" value="<%= order.getOrderId() %>">
                        <select name="status"><option value="confirmed">confirmed</option><option value="packed">packed</option><option value="shipped">shipped</option><option value="delivered">delivered</option></select>
                        <input name="trackingNumber" placeholder="Tracking">
                        <button class="btn primary" type="submit">Update</button>
                    </form>
                    <% } %>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
