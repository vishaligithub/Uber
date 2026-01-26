package splitwise.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class Expense {
    private String id;
    private String description;
    private String groupId;
    private List<String> usersList = new ArrayList<>();
    private String paidBy;
    private Map<String, Double> participants = new HashMap<>();
    private double amountPaid;

    public Expense(String id, String description, String groupId, List<String> usersList, String paidBy, double amountPaid) {
        this.id = id;
        this.description = description;
        this.groupId = groupId;
        this.usersList = usersList;
        this.paidBy = paidBy;
        this.amountPaid = amountPaid;
    }
}
