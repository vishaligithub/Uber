package LibraryManagement;

import java.util.List;
import java.util.Optional;

public class FirstAvailableCopySelectionStrategy implements BookCopySelectionStrategy{


    @Override
    public Optional<BookCopy> selectAvailable(List<BookCopy> copies) {
        return copies.stream().filter(copy -> copy.getBookCopyStatus().equals(BookCopyStatus.AVAILABLE)).findFirst();
    }
}
