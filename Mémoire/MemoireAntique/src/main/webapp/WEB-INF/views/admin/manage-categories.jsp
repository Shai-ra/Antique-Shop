<%@ page import="java.util.List,model.Category" %>
<% request.setAttribute("pageTitle", "Manage Categories"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Category> categories = (List<Category>) request.getAttribute("categories");
%>
<section class="section">
    <p class="eyebrow">Catalogue Taxonomy</p>
    <h1>Categories</h1>
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/admin/category/add">
        <div><label>Name</label><input name="name" required></div>
        <div><label>Display Order</label><input type="number" name="displayOrder" value="0"></div>
        <div class="full"><label>Description</label><input name="description"></div>
        <div class="full"><label>Image URL</label><input name="imageUrl"></div>
        <div class="full"><button class="btn primary" type="submit">Add Category</button></div>
    </form>
    <table class="data-table">
        <thead><tr><th>Name</th><th>Description</th><th>Items</th><th>Actions</th></tr></thead>
        <tbody>
        <% if (categories != null) { for (Category c : categories) { %>
            <tr>
                <td><%= c.getName() %></td><td><%= c.getDescription() %></td><td><%= c.getItemCount() %></td>
                <td class="inline-actions">
                    <form method="post" action="<%= request.getContextPath() %>/admin/category/edit">
                        <input type="hidden" name="categoryId" value="<%= c.getCategoryId() %>">
                        <input name="name" value="<%= c.getName() %>">
                        <input name="description" value="<%= c.getDescription() == null ? "" : c.getDescription() %>">
                        <input type="hidden" name="imageUrl" value="<%= c.getImageUrl() == null ? "" : c.getImageUrl() %>">
                        <input type="hidden" name="displayOrder" value="<%= c.getDisplayOrder() %>">
                        <button class="btn ghost" type="submit">Save</button>
                    </form>
                    <form method="post" action="<%= request.getContextPath() %>/admin/category/delete">
                        <input type="hidden" name="categoryId" value="<%= c.getCategoryId() %>">
                        <button class="btn danger" type="submit" data-confirm="Delete category?">Delete</button>
                    </form>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
