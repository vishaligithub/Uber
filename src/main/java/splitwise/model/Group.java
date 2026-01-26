package splitwise.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data

public class Group {

    private String id;
    private String name;
    private List<User> users = new ArrayList<>();
    private Map<String, Expense> expenseMap = new HashMap<>();
    private Map<String, Map<String, Double>> balanceMap = new HashMap<>();

    public Group(String id, String name, List<User> users) {
        this.id = id;
        this.name = name;
        this.users = users;
    }
}
