<%@ page import="java.util.List,model.Discount,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Manage Discounts"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Discount> discounts = (List<Discount>) request.getAttribute("discounts");
%>
<section class="section">
    <p class="eyebrow">Promotions</p>
    <h1>Discount Codes</h1>
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/admin/discount/add">
        <div><label>Code</label><input name="code" required></div>
        <div><label>Type</label><select name="discountType"><option value="percent">Percent</option><option value="fixed">Fixed</option></select></div>
        <div><label>Value</label><input type="number" step="0.01" name="discountValue" required></div>
        <div><label>Min Order</label><input type="number" step="0.01" name="minOrderAmount" value="0"></div>
        <div><label>Max Uses</label><input type="number" name="maxUses"></div>
        <div><label>Expires At</label><input type="date" name="expiresAt"></div>
        <div class="full"><button class="btn primary" type="submit">Add Discount</button></div>
    </form>
    <table class="data-table">
        <thead><tr><th>Code</th><th>Type</th><th>Value</th><th>Min</th><th>Uses</th><th>Active</th><th></th></tr></thead>
        <tbody>
        <% if (discounts != null) { for (Discount d : discounts) { %>
            <tr>
                <td><%= d.getCode() %></td><td><%= d.getDiscountType() %></td><td><%= d.getDiscountValue() %></td><td><%= CurrencyUtil.format(d.getMinOrderAmount()) %></td><td><%= d.getUsesCount() %>/<%= d.getMaxUses() == null ? "∞" : d.getMaxUses() %></td><td><%= d.isActive() ? "Yes" : "No" %></td>
                <td>
                    <form method="post" action="<%= request.getContextPath() %>/admin/discount/delete">
                        <input type="hidden" name="discountId" value="<%= d.getDiscountId() %>">
                        <button class="btn danger" type="submit" data-confirm="Delete discount?">Delete</button>
                    </form>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
