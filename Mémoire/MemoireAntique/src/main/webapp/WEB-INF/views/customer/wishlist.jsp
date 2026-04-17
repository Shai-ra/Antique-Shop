<%@ page import="java.util.List,model.Wishlist,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "Wishlist"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Wishlist> wishlist = (List<Wishlist>) request.getAttribute("wishlist");
%>
<section class="section">
    <p class="eyebrow">Saved Pieces</p>
    <h1>Wishlist</h1>
    <% if (wishlist == null || wishlist.isEmpty()) { %>
        <div class="panel center"><h2>Your wishlist is empty</h2><a class="btn primary" href="<%= request.getContextPath() %>/shop">Browse Shop</a></div>
    <% } else { %>
        <div class="gallery-grid">
            <% for (Wishlist wish : wishlist) { %>
                <article class="item-card">
                    <a class="image-wrap" href="<%= request.getContextPath() %>/item/<%= wish.getItemId() %>"><img src="<%= wish.getImageUrl() %>" alt="<%= wish.getItemName() %>"></a>
                    <div class="card-body">
                        <p class="meta"><%= wish.isInStock() ? "In Stock" : "Out of Stock" %></p>
                        <h3><%= wish.getItemName() %></h3>
                        <p class="price"><%= CurrencyUtil.format(wish.getPrice()) %></p>
                        <div class="inline-actions">
                            <form method="post" action="<%= request.getContextPath() %>/wishlist/move-to-cart">
                                <input type="hidden" name="itemId" value="<%= wish.getItemId() %>">
                                <button class="btn primary" type="submit">Move to Cart</button>
                            </form>
                            <form method="post" action="<%= request.getContextPath() %>/wishlist/remove">
                                <input type="hidden" name="itemId" value="<%= wish.getItemId() %>">
                                <button class="btn ghost" type="submit">Remove</button>
                            </form>
                        </div>
                    </div>
                </article>
            <% } %>
        </div>
    <% } %>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
