<%@ page import="java.util.List,model.ContactMessage" %>
<% request.setAttribute("pageTitle", "Messages"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<ContactMessage> messages = (List<ContactMessage>) request.getAttribute("messages");
%>
<section class="section">
    <p class="eyebrow">Contact Desk</p>
    <h1>Messages</h1>
    <table class="data-table">
        <thead><tr><th>Name</th><th>Email</th><th>Subject</th><th>Message</th><th>Read</th><th></th></tr></thead>
        <tbody>
        <% if (messages != null) { for (ContactMessage m : messages) { %>
            <tr>
                <td><%= m.getName() %></td><td><%= m.getEmail() %></td><td><%= m.getSubject() %></td><td><%= m.getMessage() %></td><td><%= m.isRead() ? "Yes" : "No" %></td>
                <td><form method="post" action="<%= request.getContextPath() %>/admin/messages/read"><input type="hidden" name="messageId" value="<%= m.getMessageId() %>"><button class="btn ghost" type="submit">Mark Read</button></form></td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
