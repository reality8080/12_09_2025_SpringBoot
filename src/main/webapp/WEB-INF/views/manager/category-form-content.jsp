<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="flex justify-between mb-4">
    <a href="/manager/categories" class="text-blue-500 hover:underline">Back to Categories</a>
</div>
<form action="${not empty category.cateid ? '/manager/categories/update/' + category.cateid : '/manager/categories/create'}" method="POST" class="space-y-4">
    <div>
        <label for="catename" class="block text-sm font-medium text-gray-700">Category Name</label>
        <input type="text" id="catename" name="catename" value="${category.catename}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
    </div>
    <div>
        <label for="images" class="block text-sm font-medium text-gray-700">Images</label>
        <input type="text" id="images" name="images" value="${category.images}" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" />
    </div>
    <button type="submit" class="w-full bg-blue-500 text-white p-2 rounded-md hover:bg-blue-600">Save</button>
</form>