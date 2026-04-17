package controller;

import dao.ItemDAO;
import dao.WishlistDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Item;
import model.User;
import util.RequestUtil;

@WebServlet("/item/*")
public class ItemController extends HttpServlet {
    private final ItemDAO itemDAO = new ItemDAO();
    private final WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int itemId = extractItemId(request);
            Item item = itemDAO.getItemById(itemId);
            if (item == null || !item.isActive()) {
                RequestUtil.flash(request, "error", "That catalogue record is no longer available.");
                response.sendRedirect(request.getContextPath() + "/shop");
                return;
            }
            User user = RequestUtil.currentUser(request);
            request.setAttribute("item", item);
            request.setAttribute("relatedItems", itemDAO.getItemsByCategory(item.getCategoryId(), 4));
            request.setAttribute("inWishlist", user != null && wishlistDAO.isInWishlist(user.getUserId(), itemId));
            request.getRequestDispatcher("/WEB-INF/views/public/item-detail.jsp").forward(request, response);
        } catch (Exception e) {
            RequestUtil.flash(request, "error", "Choose an item from the live catalogue.");
            response.sendRedirect(request.getContextPath() + "/shop");
        }
    }

    private int extractItemId(HttpServletRequest request) {
        String path = RequestUtil.path(request);
        String[] segments = path.split("/");
        for (String segment : segments) {
            if (segment.matches("[0-9]+")) {
                return Integer.parseInt(segment);
            }
        }
        throw new IllegalArgumentException("Missing item id");
    }
}

