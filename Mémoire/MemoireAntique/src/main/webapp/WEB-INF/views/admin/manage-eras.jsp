<%@ page import="java.util.List,model.Era" %>
<% request.setAttribute("pageTitle", "Manage Eras"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Era> eras = (List<Era>) request.getAttribute("eras");
%>
<section class="section">
    <p class="eyebrow">Historical Periods</p>
    <h1>Eras</h1>
    <form class="form-panel form-grid" method="post" action="<%= request.getContextPath() %>/admin/era/add">
        <div><label>Name</label><input name="name" required></div>
        <div><label>Period</label><input name="period"></div>
        <div class="full"><label>Description</label><input name="description"></div>
        <div class="full"><button class="btn primary" type="submit">Add Era</button></div>
    </form>
    <table class="data-table">
        <thead><tr><th>Name</th><th>Period</th><th>Description</th><th>Actions</th></tr></thead>
        <tbody>
        <% if (eras != null) { for (Era e : eras) { %>
            <tr>
                <td><%= e.getName() %></td><td><%= e.getPeriod() %></td><td><%= e.getDescription() %></td>
                <td class="inline-actions">
                    <form method="post" action="<%= request.getContextPath() %>/admin/era/edit">
                        <input type="hidden" name="eraId" value="<%= e.getEraId() %>">
                        <input name="name" value="<%= e.getName() %>">
                        <input name="period" value="<%= e.getPeriod() == null ? "" : e.getPeriod() %>">
                        <input name="description" value="<%= e.getDescription() == null ? "" : e.getDescription() %>">
                        <button class="btn ghost" type="submit">Save</button>
                    </form>
                    <form method="post" action="<%= request.getContextPath() %>/admin/era/delete">
                        <input type="hidden" name="eraId" value="<%= e.getEraId() %>">
                        <button class="btn danger" type="submit" data-confirm="Delete era?">Delete</button>
                    </form>
                </td>
            </tr>
        <% }} %>
        </tbody>
    </table>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
