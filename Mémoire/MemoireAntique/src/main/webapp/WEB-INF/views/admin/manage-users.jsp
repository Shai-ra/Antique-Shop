<%@ page import="java.util.List,model.User" %>
<% request.setAttribute("pageTitle", "Manage Users"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<User> users = (List<User>) request.getAttribute("users");
%>
<section class="section">
    <p class="eyebrow">Account Governance</p>
    <h1>Manage Users</h1>
    <form class="form-panel" method="get" action="<%= request.getContextPath() %>/admin/users"><label>Search</label><input name="q" placeholder="Name, email, phone"></form>
    <table class="data-table">
        <thead><tr><th>Name</th><th>Email</th><th>Phone</th><th>Role</th><th>Active</th><th>Actions</th></tr></thead>
        <tbody>
        <% if (users != null) { for (User user : users) { %>
            <tr>
                <td><%= user.getFullName() %></td><td><%= user.getEmail() %></td><td><%= user.getPhone() %></td>
                <td>
                    <form method="post" action="<%= request.getContextPath() %>/admin/user/change-role">
                        <input type="hidden" name="userId" value="<%= user.getUserId() %>">
                        <select name="role"><option <%= "customer".equals(user.getRole()) ? "selected" : "" %>>customer</option><option <%= "staff".equals(user.getRole()) ? "selected" : "" %>>staff</option><option <%= "admin".equals(user.getRole()) ? "selected" : "" %>>admin</option></select>
                        <button class="btn ghost" type="submit">Save</button>
                    </form>
                </td>
                <td><%= user.isActive() ? "Yes" : "No" %></td>
                <td>
                    <form method="post" action="<%= request.getContextPath() %>/admin/user/toggle-active">
                        <input type="hidden" name="userId" value="<%= user.getUserId() %>">
                        <input type="hidden" name="active" value="<%= !user.isActive() %>">
                        <button class="btn <%= user.isActive() ? "danger" : "primary" %>" type="submit"><%= user.isActive() ? "Deactivate" : "Activate" %></button>
                    </form>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
