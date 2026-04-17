package controller;

import dao.CategoryDAO;
import dao.ContactDAO;
import dao.DiscountDAO;
import dao.EraDAO;
import dao.OrderDAO;
import dao.PenaltyDAO;
import dao.UserDAO;
import java.io.IOException;
import java.sql.Timestamp;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Category;
import model.Discount;
import model.Era;
import service.PenaltyService;
import service.ReportService;
import util.RequestUtil;
import util.ValidationUtil;

@WebServlet("/admin/*")
public class AdminController extends HttpServlet {
    private final ReportService reportService = new ReportService();
    private final UserDAO userDAO = new UserDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final EraDAO eraDAO = new EraDAO();
    private final DiscountDAO discountDAO = new DiscountDAO();
    private final ContactDAO contactDAO = new ContactDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    private final PenaltyDAO penaltyDAO = new PenaltyDAO();
    private final PenaltyService penaltyService = new PenaltyService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = RequestUtil.path(request);
        try {
            if ("/dashboard".equals(path) || "/".equals(path)) {
                request.setAttribute("stats", reportService.getDashboardStats());
                request.setAttribute("recentOrders", orderDAO.getRecentOrders(10));
                request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
            } else if ("/users".equals(path)) {
                String q = request.getParameter("q");
                request.setAttribute("users", ValidationUtil.isNotEmpty(q) ? userDAO.searchUsers(q) : userDAO.getAllUsers());
                request.getRequestDispatcher("/WEB-INF/views/admin/manage-users.jsp").forward(request, response);
            } else if ("/categories".equals(path)) {
                request.setAttribute("categories", categoryDAO.getAllCategories());
                request.getRequestDispatcher("/WEB-INF/views/admin/manage-categories.jsp").forward(request, response);
            } else if ("/eras".equals(path)) {
                request.setAttribute("eras", eraDAO.getAllEras());
                request.getRequestDispatcher("/WEB-INF/views/admin/manage-eras.jsp").forward(request, response);
            } else if ("/discounts".equals(path)) {
                request.setAttribute("discounts", discountDAO.getAllDiscounts());
                request.getRequestDispatcher("/WEB-INF/views/admin/manage-discounts.jsp").forward(request, response);
            } else if ("/penalties".equals(path)) {
                request.setAttribute("penalties", penaltyDAO.getAllPenalties());
                request.setAttribute("customers", userDAO.getCustomers());
                request.getRequestDispatcher("/WEB-INF/views/admin/manage-penalties.jsp").forward(request, response);
            } else if ("/messages".equals(path)) {
                request.setAttribute("messages", contactDAO.getAllMessages(false));
                request.getRequestDispatcher("/WEB-INF/views/admin/messages.jsp").forward(request, response);
            } else if ("/reports".equals(path)) {
                request.setAttribute("stats", reportService.getDashboardStats());
                request.setAttribute("orders", orderDAO.getAllOrders(request.getParameter("status"), 100, 0));
                request.getRequestDispatcher("/WEB-INF/views/admin/reports.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            }
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = RequestUtil.path(request);
        try {
            if ("/user/toggle-active".equals(path)) {
                userDAO.setActiveStatus(ValidationUtil.parseInt(request.getParameter("userId"), 0),
                        Boolean.parseBoolean(request.getParameter("active")));
                RequestUtil.flash(request, "success", "User status updated.");
                response.sendRedirect(request.getContextPath() + "/admin/users");
            } else if ("/user/change-role".equals(path)) {
                userDAO.updateRole(ValidationUtil.parseInt(request.getParameter("userId"), 0), request.getParameter("role"));
                RequestUtil.flash(request, "success", "User role updated.");
                response.sendRedirect(request.getContextPath() + "/admin/users");
            } else if (path.startsWith("/category/")) {
                handleCategoryPost(request, response, path);
            } else if (path.startsWith("/era/")) {
                handleEraPost(request, response, path);
            } else if (path.startsWith("/discount/")) {
                handleDiscountPost(request, response, path);
            } else if (path.startsWith("/penalty/")) {
                handlePenaltyPost(request, response, path);
            } else if ("/messages/read".equals(path)) {
                contactDAO.markAsRead(ValidationUtil.parseInt(request.getParameter("messageId"), 0));
                RequestUtil.flash(request, "success", "Message marked as read.");
                response.sendRedirect(request.getContextPath() + "/admin/messages");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            }
        } catch (Exception e) {
            RequestUtil.flash(request, "error", e.getMessage());
            response.sendRedirect(request.getHeader("Referer") == null ? request.getContextPath() + "/admin/dashboard" : request.getHeader("Referer"));
        }
    }

    private void handleCategoryPost(HttpServletRequest request, HttpServletResponse response, String path) throws Exception {
        if ("/category/delete".equals(path)) {
            int id = ValidationUtil.parseInt(request.getParameter("categoryId"), 0);
            if (categoryDAO.getItemCountByCategory(id) > 0) {
                throw new Exception("Move or delete items from this category first.");
            }
            categoryDAO.deleteCategory(id);
        } else {
            Category category = new Category();
            category.setCategoryId(ValidationUtil.parseInt(request.getParameter("categoryId"), 0));
            category.setName(request.getParameter("name"));
            category.setDescription(request.getParameter("description"));
            category.setImageUrl(request.getParameter("imageUrl"));
            category.setDisplayOrder(ValidationUtil.parseInt(request.getParameter("displayOrder"), 0));
            if ("/category/add".equals(path)) {
                categoryDAO.insertCategory(category);
            } else {
                categoryDAO.updateCategory(category);
            }
        }
        RequestUtil.flash(request, "success", "Category changes saved.");
        response.sendRedirect(request.getContextPath() + "/admin/categories");
    }

    private void handleEraPost(HttpServletRequest request, HttpServletResponse response, String path) throws Exception {
        if ("/era/delete".equals(path)) {
            eraDAO.deleteEra(ValidationUtil.parseInt(request.getParameter("eraId"), 0));
        } else {
            Era era = new Era();
            era.setEraId(ValidationUtil.parseInt(request.getParameter("eraId"), 0));
            era.setName(request.getParameter("name"));
            era.setPeriod(request.getParameter("period"));
            era.setDescription(request.getParameter("description"));
            if ("/era/add".equals(path)) {
                eraDAO.insertEra(era);
            } else {
                eraDAO.updateEra(era);
            }
        }
        RequestUtil.flash(request, "success", "Era changes saved.");
        response.sendRedirect(request.getContextPath() + "/admin/eras");
    }

    private void handleDiscountPost(HttpServletRequest request, HttpServletResponse response, String path) throws Exception {
        if ("/discount/delete".equals(path)) {
            discountDAO.deleteDiscount(ValidationUtil.parseInt(request.getParameter("discountId"), 0));
        } else {
            Discount discount = new Discount();
            discount.setDiscountId(ValidationUtil.parseInt(request.getParameter("discountId"), 0));
            discount.setCode(request.getParameter("code").trim().toUpperCase());
            discount.setDiscountType(request.getParameter("discountType"));
            discount.setDiscountValue(ValidationUtil.parseDouble(request.getParameter("discountValue"), 0.0));
            discount.setMinOrderAmount(ValidationUtil.parseDouble(request.getParameter("minOrderAmount"), 0.0));
            discount.setMaxUses(ValidationUtil.parseInteger(request.getParameter("maxUses")));
            String expiry = request.getParameter("expiresAt");
            if (ValidationUtil.isNotEmpty(expiry)) {
                discount.setExpiresAt(Timestamp.valueOf(expiry + " 23:59:59"));
            }
            discount.setActive(!"off".equals(request.getParameter("active")));
            if ("/discount/add".equals(path)) {
                discountDAO.insertDiscount(discount);
            } else {
                discountDAO.updateDiscount(discount);
            }
        }
        RequestUtil.flash(request, "success", "Discount changes saved.");
        response.sendRedirect(request.getContextPath() + "/admin/discounts");
    }

    private void handlePenaltyPost(HttpServletRequest request, HttpServletResponse response, String path) throws Exception {
        if ("/penalty/add".equals(path)) {
            penaltyService.issuePenalty(ValidationUtil.parseInt(request.getParameter("userId"), 0),
                    ValidationUtil.parseInteger(request.getParameter("orderId")),
                    request.getParameter("reason"),
                    ValidationUtil.parseDouble(request.getParameter("amount"), 0.0));
        } else if ("/penalty/status".equals(path)) {
            penaltyDAO.updateStatus(ValidationUtil.parseInt(request.getParameter("penaltyId"), 0), request.getParameter("status"));
        }
        RequestUtil.flash(request, "success", "Penalty changes saved.");
        response.sendRedirect(request.getContextPath() + "/admin/penalties");
    }
}

