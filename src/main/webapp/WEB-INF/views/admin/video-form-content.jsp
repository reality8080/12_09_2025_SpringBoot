<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${sessionScope.user.roleid != 3}">
    <div class="container mx-auto p-4 text-center">
        <p class="text-red-500">Access Denied: Only Admin can access this page.</p>
        <a href="/admin/home" class="text-blue-500 hover:underline mt-4 inline-block">Back to Home</a>
    </div>
</c:if>
<c:if test="${sessionScope.user.roleid == 3}">
    <div class="flex justify-between mb-4">
        <a href="/admin/videos" class="text-blue-500 hover:underline">Back to Videos</a>
    </div>
    <div class="container mx-auto p-4">
        <div class="max-w-md mx-auto bg-white p-6 rounded-lg shadow-lg">
            <h2 class="text-2xl font-bold mb-4 text-center">${not empty video.videoId ? 'Edit Video' : 'Create Video'}</h2>
            <c:if test="${not empty error}">
                <p class="text-red-500 text-center mb-4">${error}</p>
            </c:if>
            <c:if test="${not empty message}">
                <p class="text-green-500 text-center mb-4">${message}</p>
            </c:if>
            <form action="${not empty video.videoId ? '/admin/videos/update/' + video.videoId : '/admin/videos/create'}" method="POST" class="space-y-4">
                <c:if test="${not empty video.videoId}">
                    <input type="hidden" name="videoId" value="${video.videoId}" />
                </c:if>
                <div>
                    <label for="title" class="block text-sm font-medium text-gray-700">Title</label>
                    <input type="text" id="title" name="title" value="${video.title}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
                </div>
                <div>
                    <label for="filePath" class="block text-sm font-medium text-gray-700">File Path</label>
                    <input type="text" id="filePath" name="filePath" value="${video.filePath}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
                </div>
                <div>
                    <label for="contentType" class="block text-sm font-medium text-gray-700">Content Type</label>
                    <input type="text" id="contentType" name="contentType" value="${video.contentType}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
                </div>
                <button type="submit" class="w-full bg-blue-500 text-white p-2 rounded-md hover:bg-blue-600">Save</button>
            </form>
        </div>
    </div>
</c:if>