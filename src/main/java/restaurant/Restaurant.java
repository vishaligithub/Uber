package restaurant;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class Restaurant {

    private String id;
    private String name;
    private List<String> pincodes = new ArrayList<>();
    private MenuItem menuItem;

}
