<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="section narrow center">
    <p class="eyebrow">500</p>
    <h1>Something Went Wrong</h1>
    <p>The system could not complete that request. Please try again later.</p>
    <a class="btn primary" href="<%= request.getContextPath() %>/home">Return Home</a>
</section>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
