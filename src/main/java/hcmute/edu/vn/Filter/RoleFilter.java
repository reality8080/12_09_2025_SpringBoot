package hcmute.edu.vn.Filter;

import hcmute.edu.vn.Entity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(urlPatterns = {"/user/*", "/manager/*", "/admin/*"})
public class RoleFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            res.sendRedirect("/login");
            return;
        }

        String path = req.getServletPath();
        int roleId = user.getRoleid();

        if (path.startsWith("/user/") && roleId != 1) {
            res.sendRedirect("/login");
            return;
        } else if (path.startsWith("/manager/") && roleId != 2) {
            res.sendRedirect("/login");
            return;
        } else if (path.startsWith("/admin/") && roleId != 3) {
            res.sendRedirect("/login");
            return;
        }

        chain.doFilter(request, response);
    }
}