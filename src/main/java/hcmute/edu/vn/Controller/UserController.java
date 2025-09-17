package hcmute.edu.vn.Controller;

import hcmute.edu.vn.Entity.User;
import hcmute.edu.vn.Service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@Controller
public class UserController {

	@Autowired
	private UserService userService;

	// Register page
	@GetMapping("/register")
	public String showRegisterForm(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}

	// Handle registration
	@PostMapping("/register")
	public String registerUser(@ModelAttribute User user, @RequestParam("roleId") int roleId,
			@RequestParam("confirmPassword") String confirmPassword, Model model) {
		// Check if passwords match
		if (!user.getPassword().equals(confirmPassword)) {
			model.addAttribute("error", "Passwords do not match");
			return "register";
		}
		// Check if email or username exists
		Optional<User> existingEmail = userService.findByEmail(user.getEmail());
		Optional<User> existingUserName = userService.findByUserName(user.getUserName());
		if (existingEmail.isPresent()) {
			model.addAttribute("error", "Email already exists");
			return "register";
		}
		if (existingUserName.isPresent()) {
			model.addAttribute("error", "Username already exists");
			return "register";
		}
		// Validate roleId
		if (roleId < 1 || roleId > 3) {
			model.addAttribute("error", "Invalid role selected");
			return "register";
		}
		// Security: Restrict admin role
//        if (roleId == 3) {
//            model.addAttribute("error", "Cannot register as Admin");
//            return "register";
//        }
		user.setRoleid(roleId);
		userService.createUser(user); // Assume password hashing in service
		return "redirect:/login";
	}

	// Login page
	@GetMapping("/login")
	public String showLoginForm() {
		return "login";
	}

	// Handle login with remember me
	@PostMapping("/login")
	public String login(@RequestParam String userName, @RequestParam String password,
			@RequestParam(required = false) boolean rememberMe, HttpSession session, HttpServletResponse response,
			Model model) {
		Optional<User> userOpt = userService.findByUserName(userName);
		if (userOpt.isPresent()) {
			User user = userOpt.get();
			// Check password (assume hashed comparison in real impl)
			if (user.getPassword().equals(password)) { // Replace with proper hash check
				session.setAttribute("user", user);
				if (rememberMe) {
					String token = UUID.randomUUID().toString();
					Cookie cookie = new Cookie("rememberMe", token);
					cookie.setMaxAge(60 * 60 * 24 * 7); // 1 week
					cookie.setPath("/");
					response.addCookie(cookie);
					user.setResetToken(token);
					userService.updateUser(user);
				}
				return redirectBasedOnRole(user.getRoleid());
			}
		}
		model.addAttribute("error", "Invalid credentials");
		return "login";
	}

	// Auto-login with remember me cookie
	@GetMapping("/auto-login")
	public String autoLogin(HttpServletRequest request, HttpSession session) {
		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if ("rememberMe".equals(cookie.getName())) {
					String token = cookie.getValue();
					Optional<User> userOpt = userService.findByResetToken(token);
					if (userOpt.isPresent()) {
						session.setAttribute("user", userOpt.get());
						return redirectBasedOnRole(userOpt.get().getRoleid());
					}
				}
			}
		}
		return "redirect:/login";
	}

	// Forget password page
	@GetMapping("/forgot-password")
	public String showForgotPasswordForm() {
		return "forgot-password";
	}

	// Handle forget password
	@PostMapping("/forgot-password")
	public String forgotPassword(@RequestParam String email, Model model) {
		Optional<User> userOpt = userService.findByEmail(email);
		if (userOpt.isPresent()) {
			User user = userOpt.get();
			String resetToken = UUID.randomUUID().toString();
			user.setResetToken(resetToken);
			userService.updateUser(user);
			model.addAttribute("message", "Reset link sent to email (simulated)");
			return "forgot-password";
		}
		model.addAttribute("error", "Email not found");
		return "forgot-password";
	}

	// Reset password page
	@GetMapping("/reset-password")
	public String showResetPasswordForm(@RequestParam String token, Model model) {
		Optional<User> userOpt = userService.findByResetToken(token);
		if (userOpt.isPresent()) {
			model.addAttribute("token", token);
			return "reset-password";
		}
		model.addAttribute("error", "Invalid token");
		return "forgot-password";
	}

	// Handle reset password
	@PostMapping("/reset-password")
	public String resetPassword(@RequestParam String token, @RequestParam String newPassword, Model model) {
		Optional<User> userOpt = userService.findByResetToken(token);
		if (userOpt.isPresent()) {
			User user = userOpt.get();
			user.setPassword(newPassword); // Hash in real impl
			user.setResetToken(null);
			userService.updateUser(user);
			return "redirect:/login";
		}
		model.addAttribute("error", "Invalid token");
		return "reset-password";
	}

	// Logout
	@GetMapping("/logout")
	public String logout(HttpSession session, HttpServletResponse response) {
		session.invalidate();
		Cookie cookie = new Cookie("rememberMe", null);
		cookie.setMaxAge(0);
		cookie.setPath("/");
		response.addCookie(cookie);
		return "redirect:/login";
	}

	// Helper to redirect based on role
	private String redirectBasedOnRole(int roleId) {
		switch (roleId) {
		case 1:
			return "redirect:/user/home"; // User
		case 2:
			return "redirect:/manager/home"; // Manager
		case 3:
			return "redirect:/admin/home"; // Admin
		default:
			return "redirect:/login";
		}
	}

	// Trong UserController.java hoặc một Controller mới
	// Thêm các phương thức để xử lý các trang chủ
	@GetMapping("/user/home")
	public String userHome(HttpSession session) {
		User user = (User) session.getAttribute("user");
		// Kiểm tra xem người dùng đã đăng nhập chưa và có đúng vai trò không
		if (user != null && user.getRoleid() == 1) {
			return "user/home"; // Trả về trang "home.jsp" trong thư mục "user"
		}
		return "redirect:/login"; // Nếu không, chuyển hướng về trang đăng nhập
	}

	// Thêm các phương thức tương tự cho manager và admin
	@GetMapping("/manager/home")
	public String managerHome(HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user != null && user.getRoleid() == 2) {
			return "manager/home"; // Trả về trang "home.jsp" trong thư mục "manager"
		}
		return "redirect:/login";
	}

	@GetMapping("/admin/home")
	public String adminHome(HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user != null && user.getRoleid() == 3) {
			return "admin/home"; // Trả về trang "home.jsp" trong thư mục "admin"
		}
		return "redirect:/login";
	}
}