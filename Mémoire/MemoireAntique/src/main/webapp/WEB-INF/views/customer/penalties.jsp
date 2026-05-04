<%@ page import="java.util.List,model.Penalty,util.CurrencyUtil" %>
<% request.setAttribute("pageTitle", "My Penalties"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    List<Penalty> penalties = (List<Penalty>) request.getAttribute("penalties");
%>
<section class="section">
    <p class="eyebrow">Customer Portal</p>
    <h1>My Penalties</h1>
    
    <div class="panel">
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Reason</th>
                    <th>Amount</th>
                    <th>Issued</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <% if (penalties != null && !penalties.isEmpty()) { %>
                    <% for (Penalty p : penalties) { %>
                        <tr>
                            <td>#<%= p.getPenaltyId() %></td>
                            <td><%= p.getReason() %></td>
                            <td><%= CurrencyUtil.format(p.getAmount()) %></td>
                            <td><%= p.getIssuedAt() %></td>
                            <td><span class="status <%= p.getStatus() %>"><%= p.getStatus() %></span></td>
                            <td>
                                <% if ("unpaid".equals(p.getStatus())) { %>
                                    <form method="post" action="<%= request.getContextPath() %>/customer/pay-penalty">
                                        <input type="hidden" name="penaltyId" value="<%= p.getPenaltyId() %>">
                                        <button class="btn primary small" type="submit" data-confirm="Proceed to pay this penalty?">Pay Now</button>
                                    </form>
                                <% } %>
                            </td>
                        </tr>
                    <% } %>
                <% } else { %>
                    <tr><td colspan="6" class="center">No penalties found.</td></tr>
                <% } %>
            </tbody>
        </table>
    </div>
    
    <div class="inline-actions" style="margin-top:24px">
        <a class="btn ghost" href="<%= request.getContextPath() %>/customer/dashboard">Back to Dashboard</a>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
