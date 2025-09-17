<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="flex justify-between mb-4">
    <a href="/manager/videos" class="text-blue-500 hover:underline">Back to Videos</a>
</div>
<form action="${not empty video.videoId ? '/manager/videos/update/' + video.videoId : '/manager/videos/create'}" method="POST" class="space-y-4">
    <div>
        <label for="title" class="block text-sm font-medium text-gray-700">Title</label>
        <input type="text" id="title" name="title" value="${video.title}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
    </div>
    <div>
        <label for="filePath" class="block text-sm font-medium text-gray-700">File Path</label>
        <input type="text" id="filePath" name="filePath" value="${video.filePath}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" />
    </div>
    <div>
        <label for="contentType" class="block text-sm font-medium text-gray-700">Content Type</label>
        <input type="text" id="contentType" name="contentType" value="${video.contentType}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" />
    </div>
    <button type="submit" class="w-full bg-blue-500 text-white p-2 rounded-md hover:bg-blue-600">Save</button>
</form>