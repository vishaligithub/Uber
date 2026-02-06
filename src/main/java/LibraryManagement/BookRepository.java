package LibraryManagement;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class BookRepository {

    private final Map<String, Book> bookMap = new ConcurrentHashMap<>();

    private final Map<String, BookCopy> bookCopyMap = new ConcurrentHashMap<>();
    private final Map<String, Set<BookCopy>> bookCopyByIsbn = new ConcurrentHashMap<>();

    public void addBook(Book book){
        bookMap.put(book.getTitle(), book);
    }

    public Book getBookByTitle(String title){
        return bookMap.getOrDefault(title, null);
    }

    public void  addBookCopy(BookCopy copy){
        bookCopyMap.put(copy.getCopyId(), copy);
        bookCopyByIsbn.computeIfAbsent(copy.getIsbn(), k -> new HashSet<>()).add(copy);
    }

    public BookCopy getCopyById(String copyId){
        return bookCopyMap.getOrDefault(copyId, null);
    }

    public Set<BookCopy> getAllCopiesBYIsbn(String isbn){
        return bookCopyByIsbn.getOrDefault(isbn, new HashSet<>());
    }

    public void updateCopy(BookCopy copy){
        bookCopyMap.put(copy.getCopyId(), copy);
        if (bookCopyByIsbn.containsKey(copy.getIsbn())){
            bookCopyByIsbn.get(copy.getIsbn()).remove(copy);
            bookCopyByIsbn.get(copy.getIsbn()).add(copy);
        }
    }

    public Optional<BookCopy> findReservedCopyByIsbnAndMemberId(String memberId, String isbn){
        return bookCopyByIsbn.get(isbn).stream()
                .filter(copy -> copy.getReservedBy().equalsIgnoreCase(memberId))
                .findFirst();
    }
}
