<%@ page import="java.util.List,model.Penalty,model.User,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Manage Penalties"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Penalty> penalties = (List<Penalty>) request.getAttribute("penalties");
    List<User> customers = (List<User>) request.getAttribute("customers");
%>
<section class="section">
    <p class="eyebrow">Fine and Penalty Management</p>
    <h1>Penalties</h1>
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/admin/penalty/add">
        <div><label>Customer</label><select name="userId"><% if (customers != null) { for (User user : customers) { %><option value="<%= user.getUserId() %>"><%= user.getFullName() %></option><% }} %></select></div>
        <div><label>Order ID</label><input type="number" name="orderId" placeholder="Optional"></div>
        <div><label>Amount</label><input type="number" step="0.01" name="amount" required></div>
        <div class="full"><label>Reason</label><input name="reason" placeholder="Late cancellation, storage fee, restoration handling" required></div>
        <div class="full"><button class="btn primary" type="submit">Issue Penalty</button></div>
    </form>
    <table class="data-table">
        <thead><tr><th>ID</th><th>Customer</th><th>Order</th><th>Reason</th><th>Amount</th><th>Status</th><th>Update</th></tr></thead>
        <tbody>
        <% if (penalties != null) { for (Penalty p : penalties) { %>
            <tr>
                <td>#<%= p.getPenaltyId() %></td><td><%= p.getCustomerName() %></td><td><%= p.getOrderId() == null ? "-" : p.getOrderId() %></td><td><%= p.getReason() %></td><td><%= CurrencyUtil.format(p.getAmount()) %></td><td><span class="status <%= p.getStatus() %>"><%= p.getStatus() %></span></td>
                <td>
                    <form method="post" action="<%= request.getContextPath() %>/admin/penalty/status">
                        <input type="hidden" name="penaltyId" value="<%= p.getPenaltyId() %>">
                        <select name="status"><option>unpaid</option><option>paid</option><option>waived</option></select>
                        <button class="btn ghost" type="submit">Save</button>
                    </form>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
