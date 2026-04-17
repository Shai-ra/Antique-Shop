<%@ page import="java.util.List,model.Item,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Inventory"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Item> items = (List<Item>) request.getAttribute("items");
    List<Item> lowStock = (List<Item>) request.getAttribute("lowStockItems");
%>
<section class="section">
    <div class="toolbar">
        <div><p class="eyebrow">Auction Ledger</p><h1>Current Inventory</h1></div>
        <a class="btn primary" href="<%= request.getContextPath() %>/staff/add-item">Acquire New Item</a>
    </div>
    <% if (lowStock != null && !lowStock.isEmpty()) { %>
        <div class="alert alert-error">Low stock alert: <%= lowStock.size() %> item(s) need attention.</div>
    <% } %>
    <form class="form-panel" action="<%= request.getContextPath() %>/staff/inventory" method="get">
        <label>Search Inventory</label>
        <input name="q" placeholder="SKU, item name, category, era">
    </form>
    <table class="data-table">
        <thead><tr><th>Object</th><th>SKU</th><th>Category</th><th>Era</th><th>Condition</th><th>Price</th><th>Stock</th><th>Status</th><th></th></tr></thead>
        <tbody>
        <% if (items != null) { for (Item item : items) { %>
            <tr>
                <td><div class="inline-actions"><img class="thumb" src="<%= item.getPrimaryImageUrl() %>" alt=""><%= item.getName() %></div></td>
                <td><%= item.getSku() %></td>
                <td><%= item.getCategoryName() %></td>
                <td><%= item.getEraName() %></td>
                <td><span class="condition <%= item.getConditionGrade() %>"><%= item.getConditionGrade() %></span></td>
                <td><%= CurrencyUtil.format(item.getPrice()) %></td>
                <td><%= item.getStockQty() %></td>
                <td><%= item.isActive() ? "Active" : "Archived" %></td>
                <td class="inline-actions">
                    <a class="btn ghost" href="<%= request.getContextPath() %>/staff/edit-item?id=<%= item.getItemId() %>">Edit</a>
                    <form method="post" action="<%= request.getContextPath() %>/staff/delete-item">
                        <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                        <button class="btn danger" type="submit" data-confirm="Archive this item?">Archive</button>
                    </form>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
