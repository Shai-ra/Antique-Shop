package service;

import dao.ContactDAO;
import dao.ItemDAO;
import dao.OrderDAO;
import dao.PenaltyDAO;
import dao.UserDAO;
import java.util.HashMap;
import java.util.Map;

public class ReportService {
    private final OrderDAO orderDAO = new OrderDAO();
    private final UserDAO userDAO = new UserDAO();
    private final ItemDAO itemDAO = new ItemDAO();
    private final ContactDAO contactDAO = new ContactDAO();
    private final PenaltyDAO penaltyDAO = new PenaltyDAO();

    public Map<String, Object> getDashboardStats() throws Exception {
        Map<String, Object> stats = new HashMap<String, Object>();
        stats.put("totalRevenue", orderDAO.getTotalRevenue());
        stats.put("totalOrders", orderDAO.getTotalOrderCount());
        stats.put("totalCustomers", userDAO.getTotalCustomerCount());
        stats.put("totalActiveItems", itemDAO.getTotalActiveItemCount());
        stats.put("ordersByStatus", orderDAO.getOrderCountByStatus());
        stats.put("lowStockItems", itemDAO.getLowStockItems(3));
        stats.put("unreadMessages", contactDAO.getUnreadCount());
        stats.put("outstandingPenalties", penaltyDAO.getOutstandingTotal());
        return stats;
    }
}
