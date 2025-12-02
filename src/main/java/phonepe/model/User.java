package phonepe.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class User {
    private int id;
    private String name;
    private String phoneNumber;
    private String email;

    private List<String> bankAccountIds = new ArrayList<>();
    private List<String> vpas = new ArrayList<>();
}
