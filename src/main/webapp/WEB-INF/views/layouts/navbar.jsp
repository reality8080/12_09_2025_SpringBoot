<%@ include file="taglib.jsp" %>
<div class="w-64 bg-gray-800 text-white p-4 min-h-screen">
    <h3 class="text-xl font-semibold mb-4">Navigation</h3>
    <ul class="space-y-2">
        <c:if test="${not empty sessionScope.user}">
            <c:choose>
                <c:when test="${sessionScope.user.roleid == 1}">
                    <li><a href="/user/home" class="block p-2 hover:bg-gray-700">Home</a></li>
                    <li><a href="/user/categories" class="block p-2 hover:bg-gray-700">Categories</a></li>
                    <li><a href="/user/videos" class="block p-2 hover:bg-gray-700">Videos</a></li>
                </c:when>
                <c:when test="${sessionScope.user.roleid == 2}">
                    <li><a href="/manager/home" class="block p-2 hover:bg-gray-700">Home</a></li>
                    <li><a href="/manager/categories" class="block p-2 hover:bg-gray-700">Categories</a></li>
                    <li><a href="/manager/videos" class="block p-2 hover:bg-gray-700">Videos</a></li>
                </c:when>
                <c:when test="${sessionScope.user.roleid == 3}">
                    <li><a href="/admin/home" class="block p-2 hover:bg-gray-700">Home</a></li>
                    <li><a href="/admin/categories" class="block p-2 hover:bg-gray-700">Categories</a></li>
                    <li><a href="/admin/videos" class="block p-2 hover:bg-gray-700">Videos</a></li>
                </c:when>
            </c:choose>
            <li><a href="/logout" class="block p-2 hover:bg-gray-700 text-red-300">Logout</a></li>
        </c:if>
        <c:if test="${empty sessionScope.user}">
            <li><a href="/login" class="block p-2 hover:bg-gray-700">Login</a></li>
            <li><a href="/register" class="block p-2 hover:bg-gray-700">Register</a></li>
        </c:if>
    </ul>
</div>