<%@ page import="model.User" %>
<% request.setAttribute("pageTitle", "Profile"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    User profile = (User) request.getAttribute("profile");
%>
<section class="section split">
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/customer/profile">
        <div class="full"><p class="eyebrow">Contact Details</p><h1>Profile</h1></div>
        <div class="full"><label>Full Name</label><input name="fullName" value="<%= profile.getFullName() %>" required></div>
        <div><label>Email</label><input value="<%= profile.getEmail() %>" disabled></div>
        <div><label>Phone</label><input name="phone" value="<%= profile.getPhone() %>" required></div>
        <div class="full"><label>Address</label><textarea name="address"><%= profile.getAddress() == null ? "" : profile.getAddress() %></textarea></div>
        <div class="full"><button class="btn primary" type="submit">Update Profile</button></div>
    </form>
    <form class="form-panel" method="post" action="<%= request.getContextPath() %>/customer/change-password">
        <h2>Change Password</h2>
        <label>Old Password</label><input type="password" name="oldPassword" required>
        <label>New Password</label><input type="password" name="password" required>
        <label>Confirm Password</label><input type="password" name="confirm" required>
        <button class="btn secondary" type="submit">Change Password</button>
    </form>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
