package LibraryManagement;

import javax.lang.model.type.NullType;
import java.util.Optional;
import java.util.Set;

public class ReservationService {

    private final ReservationRepository repository;
    private final BookService bookService;

    public ReservationService(ReservationRepository repository, BookService bookService){
        this.repository = repository;
        this.bookService = bookService;
    }

    public void addReservation(Reservation reservation){
        repository.addReservation(reservation);
    }

    public Optional<Reservation> getReservationByIsbnAndMember(String memberId, String isbn){
        Set<Reservation> reservations = repository.getReservationByMemberId(memberId);
        if (reservations == null){
            return Optional.empty();
        }
        return reservations.stream()
                .filter(reservation -> reservation.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    public boolean pollHeadReservationAndReserveCopy(String isbn, String copyId){
        Reservation headReservation = repository.pollHeadReservation(isbn);
        if (headReservation!=null){
            bookService.markCopyReserved(copyId, headReservation.getMemberId());
            return true;
        }
        return false;
    }

    public void removeFromQueue(String memberId, String isbn){
        repository.removeFromQueue(isbn, memberId);
    }
}
