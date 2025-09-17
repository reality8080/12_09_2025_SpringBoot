<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="min-h-screen flex items-center justify-center bg-gray-100">
<div class="bg-white p-8 rounded-lg shadow-lg w-full max-w-lg mx-auto">        <h2 class="text-2xl font-bold mb-6 text-center">Reset Password</h2>
        <c:if test="${not empty error}">
            <p class="text-red-500 text-center">${error}</p>
        </c:if>
        <form action="/reset-password" method="POST" class="space-y-4">
            <input type="hidden" name="token" value="${token}" />
            <div>
                <label for="newPassword" class="block text-sm font-medium text-gray-700">New Password</label>
                <input type="password" id="newPassword" name="newPassword" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
            </div>
            <button type="submit" class="w-full bg-blue-500 text-white p-2 rounded-md hover:bg-blue-600">Reset Password</button>
        </form>
    </div>
</div>