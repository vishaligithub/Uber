package LibraryManagement;

import java.util.List;
import java.util.Optional;

public interface BookCopySelectionStrategy {

    Optional<BookCopy> selectAvailable(List<BookCopy> allAvailableCopies);
}
