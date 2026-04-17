package controller;

import dao.CartDAO;
import dao.OrderDAO;
import dao.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import service.CartService;
import service.OrderService;
import util.RequestUtil;

@WebServlet("/checkout")
public class CheckoutController extends HttpServlet {
    private final CartService cartService = new CartService();
    private final OrderService orderService = new OrderService();
    private final UserDAO userDAO = new UserDAO();
    private final CartDAO cartDAO = new CartDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        try {
            if (cartDAO.getCartItemCount(user.getUserId()) == 0) {
                RequestUtil.flash(request, "error", "Your cart is empty.");
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }
            String discountCode = (String) request.getSession().getAttribute("discountCode");
            request.setAttribute("cartItems", cartService.getCartItems(user.getUserId()));
            request.setAttribute("totals", cartService.calculateTotals(user.getUserId(), discountCode));
            request.setAttribute("profile", userDAO.getUserById(user.getUserId()));
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/views/cart/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        try {
            String discountCode = (String) request.getSession().getAttribute("discountCode");
            int orderId = orderService.placeOrder(user.getUserId(), request.getParameter("fullName"),
                    request.getParameter("email"), request.getParameter("phone"), request.getParameter("address"),
                    request.getParameter("paymentMethod"), discountCode);
            request.getSession().removeAttribute("discountCode");
            request.getSession().setAttribute("cartCount", cartDAO.getCartItemCount(user.getUserId()));
            request.setAttribute("order", orderDAO.getOrderById(orderId));
            RequestUtil.flash(request, "success", "Order placed successfully.");
            response.sendRedirect(request.getContextPath() + "/customer/order-detail?id=" + orderId);
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
}

