<% request.setAttribute("pageTitle", "About"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section split">
    <div>
        <p class="eyebrow">Institution and Purpose</p>
        <h1>Mémoire Antique Management System</h1>
        <p class="lead" style="color:var(--muted)">This system supports an ethical antique store by tracking authenticated items, provenance notes, customers, orders, staff workflows, admin reporting, and penalty records.</p>
        <p>The coursework problem is solved by replacing manual ledgers with searchable, role-based digital records. Customers browse and manage profiles, staff curate inventory and orders, and admins govern users, catalogue taxonomy, discounts, reports, and contact requests.</p>
    </div>
    <div class="panel">
        <h2>Major Features</h2>
        <p>Authentication with account lockout, customer portal, full catalogue search and filters, cart and checkout, staff CRUD, admin CRUD, contact messages, reports, and fine/penalty management.</p>
        <p class="meta">Built with Java, Java EE Servlets, JSP, pure CSS, MySQL, MVC, DAO, service, filter, and util packages.</p>
    </div>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
