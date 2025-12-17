package BMS.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Theatre {

    private String id;
    private String name;
    private List<Screen> screens = new ArrayList<>();
    private String location;
}
