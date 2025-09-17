package hcmute.edu.vn.Controller;

import hcmute.edu.vn.Entity.Category;
import hcmute.edu.vn.Entity.User;
import hcmute.edu.vn.Service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // User home
    @GetMapping("/user/categories")
    public String userHome(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getRoleid() != 1) return "redirect:/login";
        List<Category> categories = categoryService.getAllCategories(user.getId(), user.getRoleid());
        model.addAttribute("categories", categories);
        return "user-home";
    }

    // Manager home
    @GetMapping("/manager/categories")
    public String managerHome(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getRoleid() != 2) return "redirect:/login";
        List<Category> categories = categoryService.getAllCategories(user.getId(), user.getRoleid());
        model.addAttribute("categories", categories);
        return "manager-home";
    }

    // Admin home
    @GetMapping("/admin/categories")
    public String adminHome(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getRoleid() != 3) return "redirect:/login";
        List<Category> categories = categoryService.getAllCategories(user.getId(), user.getRoleid());
        model.addAttribute("categories", categories);
        return "admin-home";
    }

    // List categories
    @GetMapping("/{role}/categories")
    public String listCategories(@PathVariable String role, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        List<Category> categories = categoryService.getAllCategories(user.getId(), user.getRoleid());
        model.addAttribute("categories", categories);
        return role + "-categories";
    }

    // View category
    @GetMapping("/{role}/categories/{id}")
    public String viewCategory(@PathVariable String role, @PathVariable int id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        Optional<Category> category = categoryService.getCategoryById(id, user.getId(), user.getRoleid());
        if (category.isPresent()) {
            model.addAttribute("category", category.get());
            return role + "-category-view";
        }
        return "redirect:/" + role + "/home";
    }

    // Create category form
    @GetMapping("/{role}/categories/create")
    public String createCategoryForm(@PathVariable String role, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        model.addAttribute("category", new Category());
        return role + "-category-form";
    }

    // Create category
    @PostMapping("/{role}/categories/create")
    public String createCategory(@PathVariable String role, @ModelAttribute Category category, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        categoryService.createCategory(category, user.getId(), user.getRoleid());
        return "redirect:/" + role + "/home";
    }

    // Update category form
    @GetMapping("/{role}/categories/update/{id}")
    public String updateCategoryForm(@PathVariable String role, @PathVariable int id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        Optional<Category> category = categoryService.getCategoryById(id, user.getId(), user.getRoleid());
        if (category.isPresent()) {
            model.addAttribute("category", category.get());
            return role + "-category-form";
        }
        return "redirect:/" + role + "/home";
    }

    // Update category
    @PostMapping("/{role}/categories/update/{id}")
    public String updateCategory(@PathVariable String role, @PathVariable int id, @ModelAttribute Category category, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        categoryService.updateCategory(id, category, user.getId(), user.getRoleid());
        return "redirect:/" + role + "/home";
    }

    // Delete category
    @GetMapping("/{role}/categories/delete/{id}")
    public String deleteCategory(@PathVariable String role, @PathVariable int id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        categoryService.deleteCategory(id, user.getId(), user.getRoleid());
        return "redirect:/" + role + "/home";
    }

    // Helper to match role string to id
    private boolean roleMatches(int roleId, String role) {
        return (roleId == 1 && "user".equals(role)) ||
               (roleId == 2 && "manager".equals(role)) ||
               (roleId == 3 && "admin".equals(role));
    }
}