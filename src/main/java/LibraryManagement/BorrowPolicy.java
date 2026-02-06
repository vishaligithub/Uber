package LibraryManagement;

public interface BorrowPolicy {

    boolean canBorrowCopy(String memberId);
}
