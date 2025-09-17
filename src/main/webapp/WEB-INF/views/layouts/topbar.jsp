<%@ include file="taglib.jsp" %>
<div class="bg-blue-600 text-white p-2 text-center">
    <p>Time: <fmt:formatDate value="<%= new java.util.Date() %>" pattern="hh:mm a 'on' EEEE, MMMM dd, yyyy" /> (+07)</p>
    <c:if test="${not empty sessionScope.user}">
        <p class="mt-1">Welcome, ${sessionScope.user.userName} (Role: <c:choose><c:when test="${sessionScope.user.roleid == 1}">User</c:when><c:when test="${sessionScope.user.roleid == 2}">Manager</c:when><c:when test="${sessionScope.user.roleid == 3}">Admin</c:when></c:choose>)</p>
    </c:if>
</div>