package LibraryManagement;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class BorrowResult {

    private String memberId;
    private String copyId;
    private String isbn;
    private String loanId;
    private String reservationId;

    public BorrowResult(String memberId, String copyId, String isbn, String loanId) {
        this.memberId = memberId;
        this.copyId = copyId;
        this.isbn = isbn;
        this.loanId = loanId;
    }


    public BorrowResult(String memberId, String isbn, String reservationId) {
        this.memberId = memberId;
        this.isbn = isbn;
        this.reservationId = reservationId;
    }
}
