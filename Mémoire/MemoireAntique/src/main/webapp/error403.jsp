<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section narrow center">
    <p class="eyebrow">403</p>
    <h1>Access Restricted</h1>
    <p>This room of the gallery is reserved for another role.</p>
    <a class="btn primary" href="<%= request.getContextPath() %>/home">Return Home</a>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
