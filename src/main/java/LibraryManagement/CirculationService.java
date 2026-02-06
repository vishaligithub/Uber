package LibraryManagement;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class CirculationService {

    private final ReservationService reservationService;
    private final BookService bookService;
    private final BorrowPolicy borrowPolicy;
    private final LoanPeriodPolicy loanPeriodPolicy;
    private final LoanService loanService;
    private final FineRepository fineRepository;
    private final FinePolicy finePolicy;

    public CirculationService(ReservationService reservationService, BookService bookService,
                              BorrowPolicy borrowPolicy, LoanPeriodPolicy loanPeriodPolicy,
                              LoanService loanService, FineRepository fineRepository, FinePolicy finePolicy){
        this.reservationService = reservationService;
        this.bookService = bookService;
        this.borrowPolicy = borrowPolicy;
        this.loanPeriodPolicy = loanPeriodPolicy;
        this.loanService = loanService;
        this.fineRepository = fineRepository;
        this.finePolicy = finePolicy;
    }

    public BorrowResult borrowBook(String memberId, String isbn){
        borrowPolicy.canBorrowCopy(memberId);
        Optional<BookCopy> reservedCopyByIsbnAndMemberId = bookService.findReservedCopyByIsbnAndMemberId(memberId, isbn);
        if (reservedCopyByIsbnAndMemberId.isPresent()){
            BookCopy copy = reservedCopyByIsbnAndMemberId.get();
            return getBorrowResult(memberId, copy);
        }
        Optional<BookCopy> availableCopyByIsbn = bookService.getAvailableCopyByIsbn(isbn);

        Optional<Reservation> reservation = reservationService.getReservationByIsbnAndMember(memberId, isbn);
        if (reservation.isPresent()){
            if (availableCopyByIsbn.isPresent()){
                BookCopy copy = availableCopyByIsbn.get();
                reservationService.removeFromQueue(memberId,isbn);
                return getBorrowResult(memberId, copy);
            }else {
                return new  BorrowResult(memberId, isbn, reservation.get().getId());
            }
        }else {
            if (availableCopyByIsbn.isPresent()){
                BookCopy copy = availableCopyByIsbn.get();
                return getBorrowResult(memberId, copy);
            }else {
                String id = UUID.randomUUID().toString();
                reservationService.addReservation(new Reservation(id, isbn, memberId,
                        ReservationStatus.WAITING, System.currentTimeMillis()));
                return new BorrowResult(memberId, isbn, id);
            }
        }
    }

    private BorrowResult getBorrowResult(String memberId, BookCopy copy) {
        bookService.markCopyLoaned(copy.getCopyId());
        long dueDate = loanPeriodPolicy.calculateLoanPeriod(System.currentTimeMillis());
        Loan loan = new Loan(UUID.randomUUID().toString(), copy.getCopyId() , memberId, System.currentTimeMillis(),
                dueDate, 0L);
        loanService.saveLoans(loan);
        return new BorrowResult(memberId, copy.getCopyId(), copy.getIsbn(), loan.getId());
    }


    public void returnCopy(String memberId, String copyId){
        Loan loanByCopyId = loanService.getLoanByCopyId(copyId);
        if (loanByCopyId == null){
            throw new IllegalStateException("loan not found");
        }
        if (!loanByCopyId.getMemberId().equalsIgnoreCase(memberId)){
            throw new IllegalStateException("not loaned by same user");
        }

        double fine = finePolicy.calculateFine(loanByCopyId);
        if (fine>0){
            Fine finObj =  new Fine(UUID.randomUUID().toString(), loanByCopyId.getId(), fine, memberId,
                    FineStatus.UNPAID, System.currentTimeMillis());
            fineRepository.addFine(finObj);
            System.out.println("fine is created "+finObj);
        }

        loanService.clearLoan(loanByCopyId);
        BookCopy copy = bookService.getCopyByCopyId(copyId);
        if (!reservationService.pollHeadReservationAndReserveCopy(copy.getIsbn(), copyId))
            bookService.markCopyAvailable(copyId);
    }

    public void finesByMemberId(String memberId){
        Set<Fine> finesForUser = fineRepository.getFinesForUser(memberId);
        System.out.println("current fine "+finesForUser + " for userId "+memberId);
    }

    public void areCopiesAvailable(String isbn){
        Set<BookCopy> copies = bookService.getCopies(isbn);
        System.out.println(" available copies "+copies+" for isbn "+isbn);
    }

    public void loansByUser(String memberID){
        Set<Loan> loansByUserId = loanService.getLoansByUserId(memberID);
        System.out.println(" current loand"+loansByUserId+ " for memberID "+memberID);
    }
}
