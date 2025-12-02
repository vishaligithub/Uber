package phonepe.model;

import lombok.Data;

@Data
public class Vpa {

    private String vpaId;
    private String vpaAddress;
    private String linkedBankAccountId;
    private boolean primary;
    private String mobileNumber;
    private int upiPin;
}
