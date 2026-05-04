<%@ page import="java.util.List,model.Item,model.ItemImage,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Item Detail"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    Item item = (Item) request.getAttribute("item");
    List<Item> relatedItems = (List<Item>) request.getAttribute("relatedItems");
    Boolean inWishlist = (Boolean) request.getAttribute("inWishlist");
    String primary = item.getPrimaryImageUrl() == null ? "https://images.unsplash.com/photo-1618331835717-801e976710b2?q=80&w=1200" : item.getPrimaryImageUrl();
%>
<section class="product-detail">
    <div>
        <div class="product-image">
            <img id="mainImage" src="<%= primary %>" alt="<%= item.getName() %>">
        </div>
        <% if (item.getImages() != null && !item.getImages().isEmpty()) { %>
            <div class="inline-actions" style="margin-top:14px">
                <% for (ItemImage image : item.getImages()) { %>
                    <img class="thumb thumb-img" src="<%= image.getImageUrl() %>" alt="Item thumbnail">
                <% } %>
            </div>
        <% } %>
    </div>
    <article>
        <p class="eyebrow"><%= item.getCategoryName() %> · <%= item.getSku() %></p>
        <h1><%= item.getName() %></h1>
        <p class="lead" style="color:var(--muted)"><%= item.getDescription() == null ? "" : item.getDescription() %></p>
        <p><span class="price" style="font-size:28px"><%= CurrencyUtil.format(item.getPrice()) %></span>
        <% if (item.getOriginalPrice() != null) { %><span class="was-price"><%= CurrencyUtil.format(item.getOriginalPrice()) %></span><% } %></p>
        <p><span class="condition <%= item.getConditionGrade() %>"><%= item.getConditionGrade() %></span></p>
        <div class="details-list">
            <div><span class="meta">Era</span><br><%= item.getEraName() == null ? "Unknown" : item.getEraName() %></div>
            <div><span class="meta">Origin</span><br><%= item.getOriginCountry() %></div>
            <div><span class="meta">Approx. Year</span><br><%= item.getApproximateYear() %></div>
            <div><span class="meta">Material</span><br><%= item.getMaterial() %></div>
            <div><span class="meta">Dimensions</span><br><%= item.getDimensions() %></div>
            <div><span class="meta">Weight</span><br><%= item.getWeightKg() %> kg</div>
        </div>
        <div class="panel">
            <h3>Historical Provenance</h3>
            <p><%= item.getProvenance() == null ? "Provenance documentation is being reviewed." : item.getProvenance() %></p>
            <h3>Condition Notes</h3>
            <p><%= item.getConditionNotes() == null ? "No condition notes recorded." : item.getConditionNotes() %></p>
        </div>
        <div class="inline-actions" style="margin-top:20px">
            <form method="post" action="<%= request.getContextPath() %>/cart/add" class="inline-actions" style="gap:10px">
                <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                <div class="qty-selector" style="display:flex; border:1px solid var(--tan-light); border-radius:4px; overflow:hidden; background:white">
                    <button type="button" class="btn ghost" style="padding:10px 15px; border:none; border-right:1px solid var(--tan-light)" onclick="this.nextElementSibling.stepDown()">-</button>
                    <input type="number" name="quantity" value="1" min="1" max="<%= item.getStockQty() %>" style="width:50px; text-align:center; border:none; font-family:inherit; font-size:16px; -moz-appearance: textfield">
                    <button type="button" class="btn ghost" style="padding:10px 15px; border:none; border-left:1px solid var(--tan-light)" onclick="this.previousElementSibling.stepUp()">+</button>
                </div>
                <button class="btn primary" type="submit" <%= item.getStockQty() < 1 ? "disabled" : "" %> style="padding:10px 30px">
                    <%= item.getStockQty() < 1 ? "Out of Stock" : "ADD TO CART" %>
                </button>
            </form>
            <form method="post" action="<%= request.getContextPath() %>/<%= Boolean.TRUE.equals(inWishlist) ? "wishlist/remove" : "wishlist/add" %>">
                <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                <button class="btn ghost" type="submit" style="padding:10px 20px"><%= Boolean.TRUE.equals(inWishlist) ? "Remove Wishlist" : "Add Wishlist" %></button>
            </form>
        </div>
    </article>
</section>

<section class="section">
    <div class="toolbar">
        <div>
            <p class="eyebrow">Curated Pairings</p>
            <h2>Related Items</h2>
        </div>
    </div>
    <div class="gallery-grid">
        <% if (relatedItems != null) { for (Item related : relatedItems) { if (related.getItemId() == item.getItemId()) continue;
            String image = related.getPrimaryImageUrl() == null ? primary : related.getPrimaryImageUrl();
        %>
            <article class="item-card">
                <a class="image-wrap" href="<%= request.getContextPath() %>/item/<%= related.getItemId() %>"><img src="<%= image %>" alt="<%= related.getName() %>"></a>
                <div class="card-body">
                    <p class="meta"><%= related.getEraName() %></p>
                    <h3><%= related.getName() %></h3>
                    <p class="price"><%= CurrencyUtil.format(related.getPrice()) %></p>
                </div>
            </article>
        <% }} %>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
