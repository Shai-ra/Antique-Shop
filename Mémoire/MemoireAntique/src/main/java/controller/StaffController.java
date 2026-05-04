package controller;

import dao.CategoryDAO;
import dao.EraDAO;
import dao.ItemDAO;
import dao.ItemImageDAO;
import dao.OrderDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import model.Item;
import model.ItemImage;
import model.User;
import service.ItemService;
import service.OrderService;
import service.ReportService;
import util.FileUploadUtil;
import util.RequestUtil;
import util.ValidationUtil;

@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5 * 1024 * 1024, maxRequestSize = 20 * 1024 * 1024)
@WebServlet("/staff/*")
public class StaffController extends HttpServlet {
    private final ReportService reportService = new ReportService();
    private final ItemDAO itemDAO = new ItemDAO();
    private final ItemService itemService = new ItemService();
    private final ItemImageDAO itemImageDAO = new ItemImageDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final EraDAO eraDAO = new EraDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = RequestUtil.path(request);
        try {
            if ("/dashboard".equals(path) || "/".equals(path)) {
                request.setAttribute("stats", reportService.getDashboardStats());
                request.setAttribute("recentOrders", orderDAO.getRecentOrders(10));
                request.getRequestDispatcher("/WEB-INF/views/staff/dashboard.jsp").forward(request, response);
            } else if ("/inventory".equals(path)) {
                String q = request.getParameter("q");
                if (ValidationUtil.isNotEmpty(q)) {
                    request.setAttribute("items", itemDAO.searchItems(q.trim(), 100, 0));
                } else {
                    request.setAttribute("items", itemDAO.getAllItems(100, 0));
                }
                request.setAttribute("lowStockItems", itemDAO.getLowStockItems(3));
                request.setAttribute("categories", categoryDAO.getAllCategories());
                request.getRequestDispatcher("/WEB-INF/views/staff/inventory.jsp").forward(request, response);
            } else if ("/add-item".equals(path)) {
                loadCatalogFormData(request);
                request.getRequestDispatcher("/WEB-INF/views/staff/add-item.jsp").forward(request, response);
            } else if ("/edit-item".equals(path)) {
                loadCatalogFormData(request);
                request.setAttribute("item", itemDAO.getItemById(ValidationUtil.parseInt(request.getParameter("id"), 0)));
                request.getRequestDispatcher("/WEB-INF/views/staff/edit-item.jsp").forward(request, response);
            } else if ("/orders".equals(path)) {
                request.setAttribute("orders", orderDAO.getAllOrders(request.getParameter("status"), 100, 0));
                request.setAttribute("status", request.getParameter("status"));
                request.getRequestDispatcher("/WEB-INF/views/staff/orders.jsp").forward(request, response);
            } else if ("/delete-image".equals(path)) {
                int imageId = ValidationUtil.parseInt(request.getParameter("imageId"), 0);
                int itemId = ValidationUtil.parseInt(request.getParameter("itemId"), 0);
                itemImageDAO.deleteImage(imageId);
                RequestUtil.flash(request, "success", "Image removed.");
                response.sendRedirect(request.getContextPath() + "/staff/edit-item?id=" + itemId);
            } else {
                response.sendRedirect(request.getContextPath() + "/staff/dashboard");
            }
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/staff/dashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = RequestUtil.path(request);
        try {
            if ("/add-item".equals(path)) {
                User user = RequestUtil.currentUser(request);
                Item item = readItem(request);
                if (!ValidationUtil.isNotEmpty(item.getName()) || item.getPrice() <= 0) {
                    throw new Exception("Item Name and valid Price are required.");
                }
                item.setAddedBy(user.getUserId());
                int itemId = itemService.saveNewItem(item);
                saveImages(request, itemId);
                RequestUtil.flash(request, "success", "Inventory item added.");
                response.sendRedirect(request.getContextPath() + "/staff/inventory");
            } else if ("/edit-item".equals(path)) {
                Item item = readItem(request);
                item.setItemId(ValidationUtil.parseInt(request.getParameter("itemId"), 0));
                if (!ValidationUtil.isNotEmpty(item.getName()) || item.getPrice() <= 0) {
                    throw new Exception("Item Name and valid Price are required.");
                }
                itemService.updateItem(item);
                saveImages(request, item.getItemId());
                RequestUtil.flash(request, "success", "Inventory item updated.");
                response.sendRedirect(request.getContextPath() + "/staff/inventory");
            } else if ("/delete-item".equals(path)) {
                itemDAO.deleteItem(ValidationUtil.parseInt(request.getParameter("itemId"), 0));
                RequestUtil.flash(request, "success", "Inventory item archived.");
                response.sendRedirect(request.getContextPath() + "/staff/inventory");
            } else if ("/order/update-status".equals(path)) {
                int orderId = ValidationUtil.parseInt(request.getParameter("orderId"), 0);
                orderService.advanceOrderStatus(orderId, request.getParameter("status"), request.getParameter("trackingNumber"));
                RequestUtil.flash(request, "success", "Order status updated.");
                response.sendRedirect(request.getContextPath() + "/staff/orders");
            } else {
                response.sendRedirect(request.getContextPath() + "/staff/dashboard");
            }
        } catch (Exception e) {
            RequestUtil.flash(request, "error", e.getMessage());
            response.sendRedirect(request.getHeader("Referer") == null ? request.getContextPath() + "/staff/dashboard" : request.getHeader("Referer"));
        }
    }

    private void loadCatalogFormData(HttpServletRequest request) throws Exception {
        request.setAttribute("categories", categoryDAO.getAllCategories());
        request.setAttribute("eras", eraDAO.getAllEras());
    }

    private Item readItem(HttpServletRequest request) {
        Item item = new Item();
        item.setCategoryId(ValidationUtil.parseInt(request.getParameter("categoryId"), 0));
        item.setEraId(ValidationUtil.parseInteger(request.getParameter("eraId")));
        item.setName(request.getParameter("name"));
        item.setDescription(request.getParameter("description"));
        item.setProvenance(request.getParameter("provenance"));
        item.setConditionGrade(request.getParameter("conditionGrade"));
        item.setConditionNotes(request.getParameter("conditionNotes"));
        item.setPrice(ValidationUtil.parseDouble(request.getParameter("price"), 0.0));
        item.setOriginalPrice(ValidationUtil.isNotEmpty(request.getParameter("originalPrice"))
                ? Double.valueOf(ValidationUtil.parseDouble(request.getParameter("originalPrice"), 0.0)) : null);
        item.setStockQty(ValidationUtil.parseInt(request.getParameter("stockQty"), 0));
        item.setSku(request.getParameter("sku"));
        item.setOriginCountry(request.getParameter("originCountry"));
        item.setApproximateYear(request.getParameter("approximateYear"));
        item.setDimensions(request.getParameter("dimensions"));
        item.setWeightKg(ValidationUtil.parseDouble(request.getParameter("weightKg"), 0.0));
        item.setMaterial(request.getParameter("material"));
        item.setFeatured("on".equals(request.getParameter("featured")));
        item.setActive(!"off".equals(request.getParameter("active")));
        return item;
    }

    private void saveImages(HttpServletRequest request, int itemId) throws Exception {
        String imageUrl = request.getParameter("imageUrl");
        if (ValidationUtil.isNotEmpty(imageUrl)) {
            ItemImage image = new ItemImage();
            image.setItemId(itemId);
            image.setImageUrl(imageUrl.trim());
            image.setPrimary(true);
            image.setDisplayOrder(1);
            itemImageDAO.insertImage(image);
        }
        String uploadDir = getServletContext().getRealPath("/uploads/items");
        for (int i = 1; i <= 5; i++) {
            Part part = request.getPart("image" + i);
            if (part != null && part.getSize() > 0) {
                ItemImage image = new ItemImage();
                image.setItemId(itemId);
                image.setImageUrl(request.getContextPath() + FileUploadUtil.saveImage(part, uploadDir));
                image.setPrimary(i == 1);
                image.setDisplayOrder(i);
                itemImageDAO.insertImage(image);
            }
        }
    }
}

