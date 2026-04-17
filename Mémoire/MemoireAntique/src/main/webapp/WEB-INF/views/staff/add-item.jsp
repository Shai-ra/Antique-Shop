<%@ page import="java.util.List,model.Category,model.Era" %>
<% request.setAttribute("pageTitle", "Add Item"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    List<Era> eras = (List<Era>) request.getAttribute("eras");
%>
<section class="section">
    <p class="eyebrow">New Acquisition</p>
    <h1>Add Inventory Item</h1>
    <form class="form-panel form-grid" method="post" enctype="multipart/form-data" action="<%= request.getContextPath() %>/staff/add-item">
        <div class="full"><label>Name</label><input name="name" required></div>
        <div><label>Category</label><select name="categoryId" required><option value="">Select</option><% if (categories != null) { for (Category c : categories) { %><option value="<%= c.getCategoryId() %>"><%= c.getName() %></option><% }} %></select></div>
        <div><label>Era</label><select name="eraId"><option value="">Select</option><% if (eras != null) { for (Era e : eras) { %><option value="<%= e.getEraId() %>"><%= e.getName() %></option><% }} %></select></div>
        <div><label>Condition</label><select name="conditionGrade" required><option>Mint</option><option>Excellent</option><option>Good</option><option>Fair</option><option>Poor</option></select></div>
        <div><label>SKU</label><input name="sku" placeholder="MA-2026-001"></div>
        <div><label>Price</label><input type="number" step="0.01" name="price" required></div>
        <div><label>Original Price</label><input type="number" step="0.01" name="originalPrice"></div>
        <div><label>Stock Qty</label><input type="number" name="stockQty" value="1" min="0"></div>
        <div><label>Origin Country</label><input name="originCountry"></div>
        <div><label>Approximate Year</label><input name="approximateYear"></div>
        <div><label>Dimensions</label><input name="dimensions"></div>
        <div><label>Weight KG</label><input type="number" step="0.01" name="weightKg"></div>
        <div><label>Material</label><input name="material"></div>
        <div class="full"><label>Description</label><textarea name="description"></textarea></div>
        <div class="full"><label>Provenance</label><textarea name="provenance"></textarea></div>
        <div class="full"><label>Condition Notes</label><textarea name="conditionNotes"></textarea></div>
        <div class="full"><label>External Image URL</label><input name="imageUrl" placeholder="https://..."></div>
        <div class="full"><label>Upload Images</label><input type="file" name="image1" class="img-upload" data-preview="preview" accept=".jpg,.jpeg,.png,.webp"><div id="preview" class="inline-actions"></div></div>
        <div><label><input type="checkbox" name="featured"> Featured item</label></div>
        <div class="full inline-actions"><button class="btn primary" type="submit">Save Record</button><a class="btn ghost" href="<%= request.getContextPath() %>/staff/inventory">Cancel</a></div>
    </form>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
