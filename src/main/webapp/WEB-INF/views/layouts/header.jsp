<%@ include file="taglib.jsp" %>
<div class="bg-white shadow-md p-4 mb-6">
    <h1 class="text-3xl font-bold text-center"><c:out value="${pageTitle}" default="Welcome" /></h1>
    <c:if test="${not empty error}">
        <p class="text-red-500 text-center mt-2">${error}</p>
    </c:if>
    <c:if test="${not empty message}">
        <p class="text-green-500 text-center mt-2">${message}</p>
    </c:if>
</div>