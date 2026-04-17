<% request.setAttribute("pageTitle", "Reset Password"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section narrow">
    <p class="eyebrow">Password Reset</p>
    <h1>Recover Your Account</h1>
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/forgot-password">
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error full"><%= request.getAttribute("error") %></div>
        <% } %>
        <div>
            <label>Email</label>
            <input type="email" name="email" required>
        </div>
        <div>
            <label>Registered Phone</label>
            <input name="phone" pattern="[0-9]{10}" required>
        </div>
        <div>
            <label>New Password</label>
            <input type="password" name="password" required>
        </div>
        <div>
            <label>Confirm Password</label>
            <input type="password" name="confirm" required>
        </div>
        <div class="full inline-actions">
            <button class="btn primary" type="submit">Reset Password</button>
            <a class="btn ghost" href="<%= request.getContextPath() %>/login">Back to Login</a>
        </div>
    </form>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
