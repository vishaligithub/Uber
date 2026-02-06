package LibraryManagement;

import java.util.List;

public class MainClass {

    public static void main(String[] args) {
        BookService bookService = new BookService(new BookRepository());
        LoanRepository loanRepository = new LoanRepository();
        MemberService memberService = new MemberService(new MemberRepository());
        FineRepository fineRepository = new FineRepository();
        ReservationService reservationService = new ReservationService(new ReservationRepository(), bookService);
        CirculationService circulationService = new CirculationService(reservationService,bookService,
                new StandardBorrowPolicy(loanRepository, fineRepository, 3),
                new FIxedTimeLoanPeriodPolicy(2), new LoanService(loanRepository), fineRepository,
                new StandardFinePolicy(3, 1));

        Member m1 = new Member("1","vishali");
        Member m2 = new Member("2","vineetha");
        Member m3 = new Member("3","pavani");
        Member m4 = new Member("4","pavani");


        memberService.addMembers(m1);
        memberService.addMembers(m2);
        memberService.addMembers(m3);
        memberService.addMembers(m4);





        Book b1 = new Book("1","java", List.of("MK"));
        Book b2 = new Book("2","DSA", List.of("LL"));

        BookCopy B1C1 = new BookCopy(b1, "b1c1");
        BookCopy B1C2 = new BookCopy(b1, "b1c2");
//        BookCopy B1C3 = new BookCopy(b1, "b1c3");

        BookCopy B2C1 = new BookCopy(b2, "b2c1");

        bookService.addBook(b1);
        bookService.addBook(b2);

        bookService.addBookCopies(List.of(B1C1, B1C2, B2C1));

        circulationService.areCopiesAvailable("1");
        circulationService.loansByUser(m1.getId());

        BorrowResult borrowResult = circulationService.borrowBook(m1.getId(), b1.getIsbn());
        System.out.println(borrowResult);

        System.out.println(circulationService.borrowBook(m2.getId(), b1.getIsbn()));
        System.out.println(circulationService.borrowBook(m3.getId(), b1.getIsbn()));
        System.out.println(circulationService.borrowBook(m4.getId(), b1.getIsbn()));


        circulationService.areCopiesAvailable("1");
        circulationService.loansByUser(m1.getId());



        circulationService.returnCopy(m1.getId(), borrowResult.getCopyId());
        circulationService.areCopiesAvailable("1");


    }
}
