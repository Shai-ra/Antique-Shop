package controller;

import dao.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import util.PasswordUtil;
import util.RequestUtil;
import util.ValidationUtil;

@WebServlet("/forgot-password")
public class ForgotPasswordController extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/auth/forgot-password.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String password = request.getParameter("password");
            String confirm = request.getParameter("confirm");
            User user = userDAO.getUserByEmail(email);
            if (user == null || !user.getPhone().equals(phone)) {
                throw new Exception("Email and phone number do not match an account.");
            }
            if (!ValidationUtil.isValidPassword(password) || !password.equals(confirm)) {
                throw new Exception("Enter a strong matching password.");
            }
            userDAO.updatePassword(user.getUserId(), PasswordUtil.hash(password));
            RequestUtil.flash(request, "success", "Password reset. You can log in now.");
            response.sendRedirect(request.getContextPath() + "/login");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/auth/forgot-password.jsp").forward(request, response);
        }
    }
}

