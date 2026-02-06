package LibraryManagement;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book){
        bookRepository.addBook(book);
    }

    public void addBookCopies(List<BookCopy> copies){
        for (BookCopy copy : copies) {
            bookRepository.addBookCopy(copy);
        }
    }

    public Set<BookCopy> getCopies(String isbn){
        return bookRepository.getAllCopiesBYIsbn(isbn);
    }

    public BookCopy getCopyByCopyId(String copyId){
        return bookRepository.getCopyById(copyId);
    }

    public void markCopyReserved(String copyId, String memberId){
        BookCopy copyById = bookRepository.getCopyById(copyId);
        if (copyById==null){
            throw new IllegalStateException("copy not found ");
        }
        copyById.setReservedBy(memberId);
        copyById.setBookCopyStatus(BookCopyStatus.RESERVED);
        bookRepository.updateCopy(copyById);
    }

    public void markCopyAvailable(String copyId){
        BookCopy copyById = bookRepository.getCopyById(copyId);
        if (copyById==null){
            throw new IllegalStateException("copy not found ");
        }
        copyById.setBookCopyStatus(BookCopyStatus.AVAILABLE);
        bookRepository.updateCopy(copyById);
    }

    public Optional<BookCopy> getAvailableCopyByIsbn(String isbn){
        Set<BookCopy> allCopiesBYIsbn = bookRepository.getAllCopiesBYIsbn(isbn);
        return allCopiesBYIsbn.stream()
                .filter(copy -> copy.getBookCopyStatus().equals(BookCopyStatus.AVAILABLE))
                .findFirst();
    }

    public void markCopyLoaned(String copyId){
        BookCopy copyById = bookRepository.getCopyById(copyId);
        if (copyById==null){
            throw new IllegalStateException("copy not found ");
        }
        copyById.setBookCopyStatus(BookCopyStatus.LOANED);
        bookRepository.updateCopy(copyById);
    }

    public Optional<BookCopy> findReservedCopyByIsbnAndMemberId(String memberId, String isbn){
        return bookRepository.findReservedCopyByIsbnAndMemberId(memberId, isbn);
    }

}
