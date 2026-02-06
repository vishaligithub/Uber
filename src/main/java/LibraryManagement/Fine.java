package LibraryManagement;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Fine {

    private String id;
    private String loanId;
    private double amount;
    private String memberId;
    private FineStatus fineStatus;
    private long createdAt;

}
