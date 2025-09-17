<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="bg-white p-8 rounded-lg shadow-lg w-full max-w-lg mx-auto">
        <h2 class="text-2xl font-bold mb-6 text-center">Forgot Password</h2>
        <c:if test="${not empty error}">
            <p class="text-red-500 text-center">${error}</p>
        </c:if>
        <c:if test="${not empty message}">
            <p class="text-green-500 text-center">${message}</p>
        </c:if>
        <form action="/forgot-password" method="POST" class="space-y-4">
            <div>
                <label for="email" class="block text-sm font-medium text-gray-700">Email</label>
                <input type="email" id="email" name="email" class="mt-1 block w-full p-2 border border-gray-300 rounded-md" required />
            </div>
            <button type="submit" class="w-full bg-blue-500 text-white p-2 rounded-md hover:bg-blue-600">Send Reset Link</button>
        </form>
        <p class="mt-4 text-center">
            Remember your password? <a href="/login" class="text-blue-500 hover:underline">Login</a>
        </p>
    </div>
</div>