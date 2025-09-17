<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="min-h-screen flex items-center justify-center bg-gray-100">
	<div class="bg-white p-8 rounded-lg shadow-lg w-full max-w-lg mx-auto">
		<h2 class="text-2xl font-bold mb-6 text-center">Register</h2>
		<c:if test="${not empty error}">
			<p class="text-red-500 text-center">${error}</p>
		</c:if>
		<form action="/register" method="POST" class="space-y-4">
			<div>
				<label for="email" class="block text-sm font-medium text-gray-700">Email</label>
				<input type="email" id="email" name="email" value="${param.email}"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required />
			</div>
			<div>
				<label for="userName"
					class="block text-sm font-medium text-gray-700">Username</label> <input
					type="text" id="userName" name="userName" value="${param.userName}"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required />
			</div>
			<div>
				<label for="fullName"
					class="block text-sm font-medium text-gray-700">Full Name</label> <input
					type="text" id="fullName" name="fullName" value="${param.fullName}"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required />
			</div>
			<div>
				<label for="password"
					class="block text-sm font-medium text-gray-700">Password</label> <input
					type="password" id="password" name="password"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required />
			</div>
			<div>
				<label for="confirmPassword"
					class="block text-sm font-medium text-gray-700">Confirm
					Password</label> <input type="password" id="confirmPassword"
					name="confirmPassword"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required />
			</div>
			<div>
				<label for="roleId" class="block text-sm font-medium text-gray-700">Role</label>
				<select id="roleId" name="roleId"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required>
					<option value="1">User</option>
					<option value="2">Manager</option>
				</select>
			</div>
			<div>
				<label for="phone" class="block text-sm font-medium text-gray-700">Phone</label>
				<input type="tel" id="phone" name="phone" value="${param.phone}"
					class="mt-1 block w-full p-2 border border-gray-300 rounded-md"
					required />
			</div>
			<button type="submit"
				class="w-full bg-blue-500 text-white p-2 rounded-md hover:bg-blue-600">Register</button>
		</form>
		<p class="mt-4 text-center">
			Already have an account? <a href="/login"
				class="text-blue-500 hover:underline">Login</a>
		</p>
	</div>
</div>