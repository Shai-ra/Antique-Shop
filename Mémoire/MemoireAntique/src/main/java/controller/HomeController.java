package controller;

import dao.CategoryDAO;
import dao.EraDAO;
import dao.ItemDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeController extends HttpServlet {
    private final ItemDAO itemDAO = new ItemDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final EraDAO eraDAO = new EraDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setAttribute("featuredItems", itemDAO.getFeaturedItems(6));
            request.setAttribute("recentItems", itemDAO.getRecentItems(4));
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.setAttribute("eras", eraDAO.getAllEras());
        } catch (Exception e) {
            request.setAttribute("error", "Unable to load home page data: " + e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/views/public/home.jsp").forward(request, response);
    }
}

