package phonepe.model;

import lombok.Data;

@Data
public class BankAccount {

    private String bankAccountId;
    private String bankName;
    private String maskedAccountNumber;
    private String ifscCode;
    private String upiHandle;
    private BankAccountStatus status;
}
