package controller;

import dao.WishlistDAO;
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

@WebServlet("/wishlist/*")
public class WishlistController extends HttpServlet {
    private final WishlistDAO wishlistDAO = new WishlistDAO();
    private final CartService cartService = new CartService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = RequestUtil.currentUser(request);
        int itemId = ValidationUtil.parseInt(request.getParameter("itemId"), 0);
        try {
            String action = RequestUtil.path(request);
            if ("/add".equals(action)) {
                wishlistDAO.addToWishlist(user.getUserId(), itemId);
                RequestUtil.flash(request, "success", "Saved to wishlist.");
            } else if ("/remove".equals(action)) {
                wishlistDAO.removeFromWishlist(user.getUserId(), itemId);
                RequestUtil.flash(request, "success", "Removed from wishlist.");
            } else if ("/move-to-cart".equals(action)) {
                cartService.addToCart(user.getUserId(), itemId);
                wishlistDAO.removeFromWishlist(user.getUserId(), itemId);
                RequestUtil.flash(request, "success", "Moved item to cart.");
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }
        } catch (Exception e) {
            RequestUtil.flash(request, "error", e.getMessage());
        }
        response.sendRedirect(request.getHeader("Referer") == null ? request.getContextPath() + "/customer/wishlist" : request.getHeader("Referer"));
    }
}

