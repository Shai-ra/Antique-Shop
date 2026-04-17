package service;

import dao.PenaltyDAO;
import model.Penalty;
import util.ValidationUtil;

public class PenaltyService {
    private final PenaltyDAO penaltyDAO = new PenaltyDAO();

    public void issuePenalty(int userId, Integer orderId, String reason, double amount) throws Exception {
        if (userId <= 0) {
            throw new Exception("Select a customer for the penalty.");
        }
        if (!ValidationUtil.isNotEmpty(reason)) {
            throw new Exception("Penalty reason is required.");
        }
        if (amount <= 0) {
            throw new Exception("Penalty amount must be positive.");
        }
        Penalty penalty = new Penalty();
        penalty.setUserId(userId);
        penalty.setOrderId(orderId);
        penalty.setReason(reason.trim());
        penalty.setAmount(amount);
        penalty.setStatus("unpaid");
        penaltyDAO.insertPenalty(penalty);
    }
}
