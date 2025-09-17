<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="flex justify-between mb-4">
    <a href="/manager/categories" class="text-blue-500 hover:underline">View All Categories</a>
    <a href="/manager/videos" class="text-blue-500 hover:underline">View All Videos</a>
    <a href="/manager/categories/create" class="text-green-500 hover:underline">Create Category</a>
</div>
<h3 class="text-2xl font-semibold mb-4">Your Categories</h3>
<c:if test="${not empty categories}">
    <table class="w-full border-collapse border border-gray-300">
        <thead>
            <tr class="bg-gray-200">
                <th class="border border-gray-300 p-2">ID</th>
                <th class="border border-gray-300 p-2">Name</th>
                <th class="border border-gray-300 p-2">Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="category" items="${categories}">
                <tr>
                    <td class="border border-gray-300 p-2">${category.cateid}</td>
                    <td class="border border-gray-300 p-2">${category.catename}</td>
                    <td class="border border-gray-300 p-2">
                        <a href="/manager/categories/${category.cateid}" class="text-blue-500 hover:underline">View</a>
                        <a href="/manager/categories/update/${category.cateid}" class="text-yellow-500 hover:underline">Edit</a>
                        <a href="/manager/categories/delete/${category.cateid}" class="text-red-500 hover:underline" onclick="return confirm('Are you sure?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</c:if>
<c:if test="${empty categories}">
    <p class="text-center text-gray-500">No categories found.</p>
</c:if>