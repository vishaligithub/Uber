package splitwise.model;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
public class User {

    private String id;
    private String name;
    private Map<String, Double> balances = new HashMap<>();

}
