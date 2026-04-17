<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section narrow center">
    <p class="eyebrow">404</p>
    <h1>Record Not Found</h1>
    <p>The requested archive entry could not be found.</p>
    <a class="btn primary" href="<%= request.getContextPath() %>/shop">Browse Collection</a>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
