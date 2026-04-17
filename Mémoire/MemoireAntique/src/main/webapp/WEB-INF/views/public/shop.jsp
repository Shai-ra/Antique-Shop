<%@ page import="java.util.List,model.Category,model.Era,model.Item,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Shop"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Item> items = (List<Item>) request.getAttribute("items");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    List<Era> eras = (List<Era>) request.getAttribute("eras");
    Integer selectedCategory = (Integer) request.getAttribute("category");
    Integer selectedEra = (Integer) request.getAttribute("era");
    String selectedCondition = (String) request.getAttribute("condition");
    int pageNo = request.getAttribute("page") == null ? 1 : (Integer) request.getAttribute("page");
    int totalPages = request.getAttribute("totalPages") == null ? 1 : (Integer) request.getAttribute("totalPages");
    double minPriceValue = request.getAttribute("minPrice") instanceof Double ? (Double) request.getAttribute("minPrice") : 0.0;
    double maxPriceValue = request.getAttribute("maxPrice") instanceof Double ? (Double) request.getAttribute("maxPrice") : 0.0;
    String pageError = (String) request.getAttribute("error");
%>
<section class="shop-layout">
    <aside>
        <form class="filter-panel" method="get" action="<%= request.getContextPath() %>/shop">
            <p class="eyebrow">Catalogue Controls</p>
            <h2>Filter</h2>
            <label>Search</label>
            <input name="q" value="<%= request.getAttribute("q") == null ? "" : request.getAttribute("q") %>" placeholder="Victorian clock">
            <label>Category</label>
            <select name="category">
                <option value="">All categories</option>
                <% if (categories != null) { for (Category category : categories) { %>
                    <option value="<%= category.getCategoryId() %>" <%= selectedCategory != null && selectedCategory == category.getCategoryId() ? "selected" : "" %>><%= category.getName() %></option>
                <% }} %>
            </select>
            <label>Era</label>
            <select name="era">
                <option value="">All eras</option>
                <% if (eras != null) { for (Era era : eras) { %>
                    <option value="<%= era.getEraId() %>" <%= selectedEra != null && selectedEra == era.getEraId() ? "selected" : "" %>><%= era.getName() %></option>
                <% }} %>
            </select>
            <label>Condition</label>
            <select name="condition">
                <option value="">Any condition</option>
                <% String[] conditions = {"Mint","Excellent","Good","Fair","Poor"}; for (String c : conditions) { %>
                    <option value="<%= c %>" <%= c.equals(selectedCondition) ? "selected" : "" %>><%= c %></option>
                <% } %>
            </select>
            <div class="form-grid">
                <div>
                    <label>Min Price</label>
                    <input type="number" name="minPrice" min="0" value="<%= minPriceValue == 0 ? "" : minPriceValue %>">
                </div>
                <div>
                    <label>Max Price</label>
                    <input type="number" name="maxPrice" min="0" value="<%= maxPriceValue == 0 ? "" : maxPriceValue %>">
                </div>
            </div>
            <label>Sort</label>
            <select name="sort">
                <option value="">Newest</option>
                <option value="price_asc" <%= "price_asc".equals(request.getAttribute("sort")) ? "selected" : "" %>>Price Low to High</option>
                <option value="price_desc" <%= "price_desc".equals(request.getAttribute("sort")) ? "selected" : "" %>>Price High to Low</option>
                <option value="oldest" <%= "oldest".equals(request.getAttribute("sort")) ? "selected" : "" %>>Oldest Era</option>
            </select>
            <div class="inline-actions">
                <button class="btn primary" type="submit">Apply</button>
                <a class="btn ghost" href="<%= request.getContextPath() %>/shop">Clear</a>
            </div>
        </form>
    </aside>
    <section>
        <div class="toolbar">
            <div>
                <p class="eyebrow"><%= request.getAttribute("total") == null ? 0 : request.getAttribute("total") %> Records</p>
                <h1>The Gallery</h1>
            </div>
        </div>
        <% if (pageError != null && !pageError.isEmpty()) { %>
            <div class="panel" style="margin-bottom: 1.5rem;">
                <p class="eyebrow">Catalogue Notice</p>
                <p><%= pageError %></p>
            </div>
        <% } %>
        <% if (items == null || items.isEmpty()) { %>
            <div class="panel center">
                <h2>No items found</h2>
                <p>No catalogue records match those filters.</p>
                <a class="btn primary" href="<%= request.getContextPath() %>/shop">Clear Filters</a>
            </div>
        <% } else { %>
            <div class="gallery-grid">
                <% for (Item item : items) {
                    String image = item.getPrimaryImageUrl() == null ? "https://images.unsplash.com/photo-1618331835717-801e976710b2?q=80&w=1200" : item.getPrimaryImageUrl();
                %>
                    <article class="item-card">
                        <a class="image-wrap" href="<%= request.getContextPath() %>/item/<%= item.getItemId() %>">
                            <img src="<%= image %>" alt="<%= item.getName() %>">
                        </a>
                        <div class="card-body">
                            <p class="meta"><%= item.getCategoryName() %> · <%= item.getEraName() == null ? "Unknown Era" : item.getEraName() %></p>
                            <h3><%= item.getName() %></h3>
                            <p><span class="condition <%= item.getConditionGrade() %>"><%= item.getConditionGrade() %></span></p>
                            <p><span class="price"><%= CurrencyUtil.format(item.getPrice()) %></span>
                            <% if (item.getOriginalPrice() != null) { %><span class="was-price"><%= CurrencyUtil.format(item.getOriginalPrice()) %></span><% } %></p>
                            <div class="inline-actions">
                                <form method="post" action="<%= request.getContextPath() %>/cart/add">
                                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                                    <button class="btn primary" type="submit" <%= item.getStockQty() < 1 ? "disabled" : "" %>>Add to Cart</button>
                                </form>
                                <form method="post" action="<%= request.getContextPath() %>/wishlist/add">
                                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                                    <button class="btn ghost" type="submit">Wishlist</button>
                                </form>
                            </div>
                        </div>
                    </article>
                <% } %>
            </div>
            <div class="section center" style="padding-bottom:0">
                <% if (pageNo > 1) { %>
                    <a class="btn ghost" href="<%= request.getContextPath() %>/shop?page=<%= pageNo - 1 %>">Previous</a>
                <% } %>
                <span class="meta">Page <%= pageNo %> of <%= totalPages %></span>
                <% if (pageNo < totalPages) { %>
                    <a class="btn ghost" href="<%= request.getContextPath() %>/shop?page=<%= pageNo + 1 %>">Next</a>
                <% } %>
            </div>
        <% } %>
    </section>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
