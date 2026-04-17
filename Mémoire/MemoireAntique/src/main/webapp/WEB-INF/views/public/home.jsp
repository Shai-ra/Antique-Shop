<%@ page import="java.util.List,model.Category,model.Era,model.Item,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Home"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    List<Era> eras = (List<Era>) request.getAttribute("eras");
    List<Item> featuredItems = (List<Item>) request.getAttribute("featuredItems");
    List<Item> recentItems = (List<Item>) request.getAttribute("recentItems");
%>
<section class="hero">
    <div class="hero-content">
        <p class="eyebrow">Private Digital Gallery</p>
        <h1>Preserving History, <em>One Piece at a Time</em></h1>
        <p class="lead">A management system and customer catalogue for rare furniture, jewellery, ceramics, books, and authenticated estate pieces.</p>
        <div class="inline-actions">
            <a class="btn primary" href="<%= request.getContextPath() %>/shop">Explore Collection</a>
            <a class="btn ghost" href="<%= request.getContextPath() %>/about">Our Story</a>
        </div>
    </div>
</section>

<section class="section">
    <div class="toolbar">
        <div>
            <p class="eyebrow">Browse the Archives</p>
            <h2>Shop by Category</h2>
        </div>
    </div>
    <div class="category-grid">
        <% if (categories != null) { for (Category category : categories) { %>
            <a class="category-tile" href="<%= request.getContextPath() %>/shop?category=<%= category.getCategoryId() %>">
                <img src="<%= category.getImageUrl() %>" alt="<%= category.getName() %>">
                <span><%= category.getName() %> (<%= category.getItemCount() %>)</span>
            </a>
        <% }} %>
    </div>
</section>

<section class="surface-band">
    <div class="section center">
        <p class="eyebrow">Timelines of Elegance</p>
        <h2>Shop by Era</h2>
        <div class="inline-actions center" style="justify-content:center">
            <% if (eras != null) { for (Era era : eras) { %>
                <a class="btn ghost" href="<%= request.getContextPath() %>/shop?era=<%= era.getEraId() %>"><%= era.getName() %> <span class="meta"><%= era.getPeriod() %></span></a>
            <% }} %>
        </div>
    </div>
</section>

<section class="section">
    <div class="toolbar">
        <div>
            <p class="eyebrow">Featured Acquisitions</p>
            <h2>Curated Highlights</h2>
        </div>
        <a class="btn ghost" href="<%= request.getContextPath() %>/shop">View All</a>
    </div>
    <div class="gallery-grid">
        <% if (featuredItems != null) { for (Item item : featuredItems) {
            String image = item.getPrimaryImageUrl() == null ? "https://images.unsplash.com/photo-1618331835717-801e976710b2?q=80&w=1200" : item.getPrimaryImageUrl();
        %>
            <article class="item-card">
                <a class="image-wrap" href="<%= request.getContextPath() %>/item/<%= item.getItemId() %>">
                    <img src="<%= image %>" alt="<%= item.getName() %>">
                </a>
                <div class="card-body">
                    <p class="meta"><%= item.getEraName() == null ? "Unattributed Era" : item.getEraName() %> · <%= item.getConditionGrade() %></p>
                    <h3><%= item.getName() %></h3>
                    <p class="price"><%= CurrencyUtil.format(item.getPrice()) %></p>
                    <form method="post" action="<%= request.getContextPath() %>/cart/add">
                        <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                        <button class="btn primary" type="submit">Add to Cart</button>
                    </form>
                </div>
            </article>
        <% }} %>
    </div>
</section>

<section class="section split">
    <div>
        <p class="eyebrow">Our Philosophy</p>
        <h2>Curators of the Forgotten and Fine</h2>
        <p>At Mémoire Antique, every item is treated as an archive record: provenance, condition notes, pricing, stock control, customer history, and fulfilment status all live in one role-aware system.</p>
        <a class="btn secondary" href="<%= request.getContextPath() %>/about">Read About the System</a>
    </div>
    <div class="panel">
        <h3>Recently Added</h3>
        <% if (recentItems != null) { for (Item item : recentItems) { %>
            <p><a href="<%= request.getContextPath() %>/item/<%= item.getItemId() %>"><%= item.getName() %></a><br><span class="meta"><%= item.getCategoryName() %> · <%= CurrencyUtil.format(item.getPrice()) %></span></p>
        <% }} %>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
