<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="flex justify-between mb-4">
    <a href="/admin/categories" class="text-blue-500 hover:underline">Back to Categories</a>
    <a href="/admin/categories/update/${category.cateid}" class="text-yellow-500 hover:underline">Edit</a>
</div>
<div class="bg-white p-6 rounded-lg shadow-lg">
    <p><strong>ID:</strong> ${category.cateid}</p>
    <p><strong>Name:</strong> ${category.catename}</p>
    <p><strong>Images:</strong> ${category.images != null ? category.images : 'None'}</p>
    <p><strong>Created by:</strong> ${category.user.userName}</p>
</div>