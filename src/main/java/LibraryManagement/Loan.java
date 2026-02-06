package LibraryManagement;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Loan {

    private String id;
    private String bookCopyId;
    private String memberId;
    private long borrowedAt;
    private long dueAt;
    private long returnedAt;


}
