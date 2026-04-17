<% request.setAttribute("pageTitle", "Contact"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section split">
    <div>
        <p class="eyebrow">Support Desk</p>
        <h1>Contact the Gallery</h1>
        <p class="lead" style="color:var(--muted)">Use this form for appraisal support, order questions, or system help. Admins can review and mark messages as read.</p>
        <p><strong>Email:</strong> support@memoireantique.com<br><strong>Phone:</strong> 9800000001<br><strong>Address:</strong> Kathmandu, Nepal</p>
    </div>
    <form class="form-panel" method="post" action="<%= request.getContextPath() %>/contact">
        <label>Name</label>
        <input name="name" required>
        <label>Email</label>
        <input type="email" name="email" required>
        <label>Subject</label>
        <input name="subject">
        <label>Message</label>
        <textarea name="message" required></textarea>
        <button class="btn primary" type="submit">Send Message</button>
    </form>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
