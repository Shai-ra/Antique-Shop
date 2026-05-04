<%@ page import="java.util.List,model.Category,model.Era,model.Item" %>
<% request.setAttribute("pageTitle", "Edit Item"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    Item item = (Item) request.getAttribute("item");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    List<Era> eras = (List<Era>) request.getAttribute("eras");
%>
<section class="section">
    <p class="eyebrow">Inventory Record</p>
    <h1>Edit Item</h1>
    <% if (item == null) { %>
        <div class="panel">Item not found.</div>
    <% } else { %>
    <form class="form-panel form-grid" method="post" enctype="multipart/form-data" action="<%= request.getContextPath() %>/staff/edit-item">
        <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
        <div class="full"><label>Name</label><input name="name" value="<%= item.getName() %>" required></div>
        <div><label>Category</label><select name="categoryId" required><% if (categories != null) { for (Category c : categories) { %><option value="<%= c.getCategoryId() %>" <%= item.getCategoryId() == c.getCategoryId() ? "selected" : "" %>><%= c.getName() %></option><% }} %></select></div>
        <div><label>Era</label><select name="eraId"><option value="">Select</option><% if (eras != null) { for (Era e : eras) { %><option value="<%= e.getEraId() %>" <%= item.getEraId() != null && item.getEraId() == e.getEraId() ? "selected" : "" %>><%= e.getName() %></option><% }} %></select></div>
        <div><label>Condition</label><select name="conditionGrade"><% String[] cond = {"Mint","Excellent","Good","Fair","Poor"}; for (String c : cond) { %><option <%= c.equals(item.getConditionGrade()) ? "selected" : "" %>><%= c %></option><% } %></select></div>
        <div><label>SKU</label><input name="sku" value="<%= item.getSku() == null ? "" : item.getSku() %>"></div>
        <div><label>Price</label><input type="number" step="0.01" name="price" value="<%= item.getPrice() %>" required></div>
        <div><label>Original Price</label><input type="number" step="0.01" name="originalPrice" value="<%= item.getOriginalPrice() == null ? "" : item.getOriginalPrice() %>"></div>
        <div><label>Stock Qty</label><input type="number" name="stockQty" value="<%= item.getStockQty() %>" min="0"></div>
        <div><label>Origin Country</label><input name="originCountry" value="<%= item.getOriginCountry() == null ? "" : item.getOriginCountry() %>"></div>
        <div><label>Approximate Year</label><input name="approximateYear" value="<%= item.getApproximateYear() == null ? "" : item.getApproximateYear() %>"></div>
        <div><label>Dimensions</label><input name="dimensions" value="<%= item.getDimensions() == null ? "" : item.getDimensions() %>"></div>
        <div><label>Weight KG</label><input type="number" step="0.01" name="weightKg" value="<%= item.getWeightKg() %>"></div>
        <div><label>Material</label><input name="material" value="<%= item.getMaterial() == null ? "" : item.getMaterial() %>"></div>
        <div class="full"><label>Description</label><textarea name="description"><%= item.getDescription() == null ? "" : item.getDescription() %></textarea></div>
        <div class="full"><label>Provenance</label><textarea name="provenance"><%= item.getProvenance() == null ? "" : item.getProvenance() %></textarea></div>
        <div class="full"><label>Condition Notes</label><textarea name="conditionNotes"><%= item.getConditionNotes() == null ? "" : item.getConditionNotes() %></textarea></div>
        
        <div class="full">
            <label>Current Images</label>
            <div class="inline-actions" style="gap:16px; margin-top:8px">
                <% if (item.getImages() != null && !item.getImages().isEmpty()) { %>
                    <% for (model.ItemImage img : item.getImages()) { %>
                        <div class="stat-card" style="padding:8px; width:120px; text-align:center">
                            <img src="<%= img.getImageUrl() %>" style="width:100px; height:100px; object-fit:cover; border-radius:4px; margin-bottom:8px">
                            <a class="btn danger small" style="padding:4px 8px; font-size:11px" 
                               href="<%= request.getContextPath() %>/staff/delete-image?imageId=<%= img.getImageId() %>&itemId=<%= item.getItemId() %>"
                               data-confirm="Delete this image permanently?">Delete</a>
                        </div>
                    <% } %>
                <% } else { %>
                    <p class="meta">No images uploaded yet.</p>
                <% } %>
            </div>
        </div>

        <div class="full"><label>Add External Image URL</label><input name="imageUrl" placeholder="https://..."></div>
        <div class="full"><label>Add Image Upload</label><input type="file" name="image1" class="img-upload" data-preview="preview" accept=".jpg,.jpeg,.png,.webp"><div id="preview" class="inline-actions"></div></div>
        <div><label><input type="checkbox" name="featured" <%= item.isFeatured() ? "checked" : "" %>> Featured item</label></div>
        <div class="full inline-actions"><button class="btn primary" type="submit">Update Record</button><a class="btn ghost" href="<%= request.getContextPath() %>/staff/inventory">Cancel</a></div>
    </form>
    <% } %>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
