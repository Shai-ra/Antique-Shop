package filter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebFilter({"/staff/*", "/admin/*"})
public class RoleFilter implements Filter {
    @Override
    public void init(jakarta.servlet.FilterConfig filterConfig) {
    }

    @Override
    public void doFilter(jakarta.servlet.ServletRequest request, jakarta.servlet.ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("loggedUser");
        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        String path = req.getRequestURI();
        if (path.contains("/admin/") && !"admin".equals(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/error403.jsp");
            return;
        }
        if (path.contains("/staff/") && !"staff".equals(user.getRole()) && !"admin".equals(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/error403.jsp");
            return;
        }
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}

