<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="flex justify-between mb-4">
    <a href="/user/home" class="text-blue-500 hover:underline">Back to Home</a>
</div>
<c:if test="${not empty videos}">
    <table class="w-full border-collapse border border-gray-300">
        <thead>
            <tr class="bg-gray-200">
                <th class="border border-gray-300 p-2">ID</th>
                <th class="border border-gray-300 p-2">Title</th>
                <th class="border border-gray-300 p-2">Category</th>
                <th class="border border-gray-300 p-2">Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="video" items="${videos}">
                <tr>
                    <td class="border border-gray-300 p-2">${video.videoId}</td>
                    <td class="border border-gray-300 p-2">${video.title}</td>
                    <td class="border border-gray-300 p-2">${video.category.catename}</td>
                    <td class="border border-gray-300 p-2">
                        <a href="/user/videos/${video.videoId}" class="text-blue-500 hover:underline">View</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</c:if>
<c:if test="${empty videos}">
    <p class="text-center text-gray-500">No videos found.</p>
</c:if>