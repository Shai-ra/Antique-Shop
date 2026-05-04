package controller;

import dao.CartDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import service.CartService;
import util.RequestUtil;
import util.ValidationUtil;

@WebServlet("/cart/*")
public class CartController extends HttpServlet {
    private final CartService cartService = new CartService();
    private final CartDAO cartDAO = new CartDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        showCart(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        try {
            String action = RequestUtil.path(request);
            int itemId = ValidationUtil.parseInt(request.getParameter("itemId"), 0);
            if ("/add".equals(action)) {
                int quantity = ValidationUtil.parseInt(request.getParameter("quantity"), 1);
                cartService.addToCart(user.getUserId(), itemId, quantity);
                request.getSession().setAttribute("cartCount", cartDAO.getCartItemCount(user.getUserId()));
                RequestUtil.flash(request, "success", "Item added to cart.");
                response.sendRedirect(request.getHeader("Referer") == null ? request.getContextPath() + "/shop" : request.getHeader("Referer"));
                return;
            }
            if ("/remove".equals(action)) {
                cartService.removeFromCart(user.getUserId(), itemId);
                request.getSession().setAttribute("cartCount", cartDAO.getCartItemCount(user.getUserId()));
                RequestUtil.flash(request, "success", "Item removed from cart.");
            } else if ("/update".equals(action)) {
                int quantity = ValidationUtil.parseInt(request.getParameter("quantity"), 1);
                cartService.updateQuantity(user.getUserId(), itemId, quantity);
                RequestUtil.flash(request, "success", "Cart quantity updated.");
            } else if ("/apply-discount".equals(action)) {
                String code = request.getParameter("discountCode");
                cartService.calculateTotals(user.getUserId(), code);
                request.getSession().setAttribute("discountCode", code.trim().toUpperCase());
                RequestUtil.flash(request, "success", "Discount code applied.");
            }
            response.sendRedirect(request.getContextPath() + "/cart");
        } catch (Exception e) {
            RequestUtil.flash(request, "error", e.getMessage());
            response.sendRedirect(request.getContextPath() + "/cart");
        }
    }

    private void showCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        try {
            String discountCode = (String) request.getSession().getAttribute("discountCode");
            request.setAttribute("cartItems", cartService.getCartItems(user.getUserId()));
            request.setAttribute("totals", cartService.calculateTotals(user.getUserId(), discountCode));
            request.setAttribute("discountCode", discountCode);
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/views/cart/cart.jsp").forward(request, response);
    }
}

