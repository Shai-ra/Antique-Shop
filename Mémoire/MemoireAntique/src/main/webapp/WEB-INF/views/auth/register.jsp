<% request.setAttribute("pageTitle", "Register"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section narrow">
    <p class="eyebrow">New Customer</p>
    <h1>Create Your Account</h1>
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/register">
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error full"><%= request.getAttribute("error") %></div>
        <% } %>
        <div class="full">
            <label>Full Name</label>
            <input name="fullName" value="<%= request.getAttribute("fullName") == null ? "" : request.getAttribute("fullName") %>" required>
        </div>
        <div>
            <label>Email</label>
            <input type="email" name="email" value="<%= request.getAttribute("email") == null ? "" : request.getAttribute("email") %>" required>
        </div>
        <div>
            <label>Phone</label>
            <input name="phone" pattern="[0-9]{10}" value="<%= request.getAttribute("phone") == null ? "" : request.getAttribute("phone") %>" required>
        </div>
        <div>
            <label>Password</label>
            <input type="password" name="password" required>
        </div>
        <div>
            <label>Confirm Password</label>
            <input type="password" name="confirm" required>
        </div>
        <div class="full inline-actions">
            <button class="btn primary" type="submit">Register</button>
            <a class="btn ghost" href="<%= request.getContextPath() %>/login">Already registered</a>
        </div>
    </form>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
