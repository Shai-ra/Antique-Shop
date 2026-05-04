package controller;

import dao.OrderDAO;
import dao.PenaltyDAO;
import dao.UserDAO;
import dao.WishlistDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Order;
import model.User;
import service.AuthService;
import service.OrderService;
import util.RequestUtil;
import util.ValidationUtil;

@WebServlet("/customer/*")
public class CustomerController extends HttpServlet {
    private final OrderDAO orderDAO = new OrderDAO();
    private final WishlistDAO wishlistDAO = new WishlistDAO();
    private final PenaltyDAO penaltyDAO = new PenaltyDAO();
    private final UserDAO userDAO = new UserDAO();
    private final AuthService authService = new AuthService();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        String path = RequestUtil.path(request);
        try {
            if ("/dashboard".equals(path) || "/".equals(path)) {
                request.setAttribute("orders", orderDAO.getOrdersByUser(user.getUserId()));
                request.setAttribute("wishlistCount", wishlistDAO.getWishlistCount(user.getUserId()));
                request.setAttribute("penalties", penaltyDAO.getPenaltiesByUser(user.getUserId()));
                request.getRequestDispatcher("/WEB-INF/views/customer/dashboard.jsp").forward(request, response);
            } else if ("/orders".equals(path)) {
                request.setAttribute("orders", orderDAO.getOrdersByUser(user.getUserId()));
                request.getRequestDispatcher("/WEB-INF/views/customer/orders.jsp").forward(request, response);
            } else if ("/order-detail".equals(path)) {
                int orderId = ValidationUtil.parseInt(request.getParameter("id"), 0);
                Order order = orderDAO.getOrderById(orderId);
                if (order == null || order.getUserId() != user.getUserId()) {
                    response.sendRedirect(request.getContextPath() + "/error403.jsp");
                    return;
                }
                request.setAttribute("order", order);
                request.getRequestDispatcher("/WEB-INF/views/customer/order-detail.jsp").forward(request, response);
            } else if ("/wishlist".equals(path)) {
                request.setAttribute("wishlist", wishlistDAO.getWishlistByUser(user.getUserId()));
                request.getRequestDispatcher("/WEB-INF/views/customer/wishlist.jsp").forward(request, response);
            } else if ("/penalties".equals(path)) {
                request.setAttribute("penalties", penaltyDAO.getPenaltiesByUser(user.getUserId()));
                request.getRequestDispatcher("/WEB-INF/views/customer/penalties.jsp").forward(request, response);
            } else if ("/profile".equals(path)) {
                request.setAttribute("profile", userDAO.getUserById(user.getUserId()));
                request.getRequestDispatcher("/WEB-INF/views/customer/profile.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/customer/dashboard");
            }
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/customer/dashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        String path = RequestUtil.path(request);
        try {
            if ("/cancel".equals(path)) {
                int orderId = ValidationUtil.parseInt(request.getParameter("orderId"), 0);
                orderService.cancelOrder(orderId, user.getUserId(), user.getRole());
                RequestUtil.flash(request, "success", "Order cancelled and stock restored.");
                response.sendRedirect(request.getContextPath() + "/customer/orders");
            } else if ("/profile".equals(path)) {
                userDAO.updateProfile(user.getUserId(), request.getParameter("fullName"),
                        request.getParameter("phone"), request.getParameter("address"));
                request.getSession().setAttribute("loggedUser", userDAO.getUserById(user.getUserId()));
                RequestUtil.flash(request, "success", "Profile updated.");
                response.sendRedirect(request.getContextPath() + "/customer/profile");
            } else if ("/change-password".equals(path)) {
                authService.changePassword(user.getUserId(), request.getParameter("oldPassword"),
                        request.getParameter("password"), request.getParameter("confirm"));
                RequestUtil.flash(request, "success", "Password changed.");
                response.sendRedirect(request.getContextPath() + "/customer/profile");
            } else if ("/pay-penalty".equals(path)) {
                int penaltyId = ValidationUtil.parseInt(request.getParameter("penaltyId"), 0);
                penaltyDAO.updateStatus(penaltyId, "paid");
                RequestUtil.flash(request, "success", "Penalty paid successfully.");
                response.sendRedirect(request.getContextPath() + "/customer/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/customer/dashboard");
            }
        } catch (Exception e) {
            RequestUtil.flash(request, "error", e.getMessage());
            response.sendRedirect(request.getHeader("Referer") == null ? request.getContextPath() + "/customer/dashboard" : request.getHeader("Referer"));
        }
    }
}

