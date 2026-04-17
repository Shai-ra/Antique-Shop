package controller;

import dao.CategoryDAO;
import dao.EraDAO;
import dao.ItemDAO;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Item;
import util.ValidationUtil;

@WebServlet("/shop")
public class ShopController extends HttpServlet {
    private final ItemDAO itemDAO = new ItemDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final EraDAO eraDAO = new EraDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int page = Math.max(1, ValidationUtil.parseInt(request.getParameter("page"), 1));
        int limit = 12;
        String q = request.getParameter("q");
        Integer categoryId = ValidationUtil.parseInteger(request.getParameter("category"));
        Integer eraId = ValidationUtil.parseInteger(request.getParameter("era"));
        String condition = request.getParameter("condition");
        double minPrice = ValidationUtil.parseDouble(request.getParameter("minPrice"), 0.0);
        double maxPrice = ValidationUtil.parseDouble(request.getParameter("maxPrice"), 0.0);
        String sort = request.getParameter("sort");
        List<Item> items = Collections.emptyList();
        int total = 0;
        String error = null;

        try {
            int offset = (page - 1) * limit;
            if (q != null && !q.trim().isEmpty()) {
                items = itemDAO.searchItems(q.trim(), limit, offset);
                total = items.size();
            } else {
                items = itemDAO.getFilteredItems(categoryId, eraId, condition, minPrice, maxPrice, sort, limit, offset);
                total = itemDAO.getFilteredItemCount(categoryId, eraId, condition, minPrice, maxPrice);
            }
        } catch (Exception e) {
            error = "Unable to load catalogue: " + e.getMessage();
        }

        try {
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.setAttribute("eras", eraDAO.getAllEras());
        } catch (Exception e) {
            if (error == null) {
                error = "Unable to load catalogue filters: " + e.getMessage();
            }
            request.setAttribute("categories", Collections.emptyList());
            request.setAttribute("eras", Collections.emptyList());
        }

        request.setAttribute("items", items);
        request.setAttribute("total", total);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", Math.max(1, (int) Math.ceil(total / (double) limit)));
        request.setAttribute("q", q);
        request.setAttribute("category", categoryId);
        request.setAttribute("era", eraId);
        request.setAttribute("condition", condition);
        request.setAttribute("minPrice", minPrice);
        request.setAttribute("maxPrice", maxPrice);
        request.setAttribute("sort", sort);
        if (error != null) {
            request.setAttribute("error", error);
        }
        request.getRequestDispatcher("/WEB-INF/views/public/shop.jsp").forward(request, response);
    }
}

