package service;

import dao.ItemDAO;
import model.Item;
import util.ValidationUtil;

public class ItemService {
    private final ItemDAO itemDAO = new ItemDAO();

    public int saveNewItem(Item item) throws Exception {
        validateItem(item);
        item.setActive(true);
        return itemDAO.insertItem(item);
    }

    public void updateItem(Item item) throws Exception {
        validateItem(item);
        itemDAO.updateItem(item);
    }

    public void validateItem(Item item) throws Exception {
        if (!ValidationUtil.isNotEmpty(item.getName()) || item.getName().trim().length() < 3) {
            throw new Exception("Item name is required and must be at least 3 characters.");
        }
        if (item.getCategoryId() <= 0) {
            throw new Exception("Please select a category.");
        }
        if (!ValidationUtil.isNotEmpty(item.getConditionGrade())) {
            throw new Exception("Please select a condition grade.");
        }
        if (item.getPrice() <= 0) {
            throw new Exception("Price must be a positive number.");
        }
        if (item.getStockQty() < 0) {
            throw new Exception("Stock quantity must be 0 or more.");
        }
    }
}
