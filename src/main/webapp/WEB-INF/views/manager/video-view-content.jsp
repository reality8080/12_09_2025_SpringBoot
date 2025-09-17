<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="flex justify-between mb-4">
    <a href="/manager/videos" class="text-blue-500 hover:underline">Back to Videos</a>
    <a href="/manager/videos/update/${video.videoId}" class="text-yellow-500 hover:underline">Edit</a>
</div>
<div class="bg-white p-6 rounded-lg shadow-lg">
    <p><strong>ID:</strong> ${video.videoId}</p>
    <p><strong>Title:</strong> ${video.title}</p>
    <p><strong>File Path:</strong> ${video.filePath != null ? video.filePath : 'None'}</p>
    <p><strong>Content Type:</strong> ${video.contentType != null ? video.contentType : 'None'}</p>
    <p><strong>Category:</strong> ${video.category.catename}</p>
</div>