package restaurant;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    private String id;
    private String mobileNumber;
    private String name;
    private Gender gender;
    private String pincode;

}

