<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="min-h-screen flex items-center justify-center bg-gray-50">
<div class="bg-white p-6 rounded-lg shadow-md w-full max-w-sm mx-auto sm:p-8 md:max-w-md">        <h2 class="text-2xl font-bold mb-5 text-center">Login</h2>
        <c:if test="${not empty error}">
            <p class="text-red-500 text-center mb-4">${error}</p>
        </c:if>
        <form action="/login" method="POST" class="space-y-3">
            <div>
                <label for="userName" class="block text-sm font-medium text-gray-700">Username</label>
                <input type="text" id="userName" name="userName" class="mt-1 block w-full p-2 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500" required />
            </div>
            <div>
                <label for="password" class="block text-sm font-medium text-gray-700">Password</label>
                <input type="password" id="password" name="password" class="mt-1 block w-full p-2 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500" required />
            </div>
            <div class="flex items-center">
                <input type="checkbox" id="rememberMe" name="rememberMe" class="h-4 w-4 text-blue-600 border-gray-300 rounded focus:ring-blue-500">
                <label for="rememberMe" class="ml-2 block text-sm text-gray-700">Remember Me</label>
            </div>
            <button type="submit" class="w-full bg-blue-500 text-white py-2 rounded-md hover:bg-blue-600 transition duration-200">Login</button>
        </form>
        <p class="mt-4 text-center text-sm">
            Don't have an account? <a href="/register" class="text-blue-500 hover:underline">Register</a> | 
            <a href="/forgot-password" class="text-blue-500 hover:underline">Forgot Password?</a>
        </p>
    </div>
</div>