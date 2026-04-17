<% request.setAttribute("pageTitle", "Login"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section narrow">
    <p class="eyebrow">Secure Access</p>
    <h1>Enter the Archive</h1>
    <form class="form-panel" method="post" action="<%= request.getContextPath() %>/login">
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error"><%= request.getAttribute("error") %></div>
        <% } %>
        <label>Email</label>
        <input type="email" name="email" value="<%= request.getAttribute("email") == null ? "" : request.getAttribute("email") %>" required>
        <label>Password</label>
        <input type="password" name="password" required>
        <div class="inline-actions">
            <button class="btn primary" type="submit">Login</button>
            <a class="btn ghost" href="<%= request.getContextPath() %>/register">Create Account</a>
            <a class="btn ghost" href="<%= request.getContextPath() %>/forgot-password">Reset Password</a>
        </div>
        <p class="meta">Demo accounts: admin@memoireantique.com / Admin@1234, staff@memoireantique.com / Staff@1234, customer@memoireantique.com / Customer@1234</p>
    </form>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
