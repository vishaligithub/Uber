package LibraryManagement;

import lombok.Data;
import lombok.ToString;

import java.util.concurrent.locks.ReentrantLock;

@Data
public class BookCopy extends Book{

    private String copyId;
    private BookCopyStatus bookCopyStatus;
    private String reservedBy = "";

    public BookCopy(Book book, String copyId){
        super(book.getIsbn(), book.getTitle(), book.getAuthors());
        this.copyId = copyId;
        this.bookCopyStatus = BookCopyStatus.AVAILABLE;
    }

    private final ReentrantLock lock = new ReentrantLock();

    @Override
    public String toString() {
        return "BookCopy{" +
                "reservedBy='" + reservedBy + '\'' +
                ", bookCopyStatus=" + bookCopyStatus +
                ", copyId='" + copyId + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookCopy)) return false;
        BookCopy that = (BookCopy) o;
        return copyId.equals(that.copyId);
    }

    @Override
    public int hashCode() {
        return copyId.hashCode();
    }
}
