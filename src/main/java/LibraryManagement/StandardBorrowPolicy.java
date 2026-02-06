package LibraryManagement;

import java.util.Set;
import java.util.stream.Collectors;

public class StandardBorrowPolicy implements BorrowPolicy {

    private final LoanRepository loanRepository;
    private final FineRepository fineRepository;
    private final int maxBooksAllowed;

    public StandardBorrowPolicy(LoanRepository loanRepository, FineRepository fineRepository, int maxBooksAllowed){
        this.loanRepository = loanRepository;
        this.fineRepository = fineRepository;
        this.maxBooksAllowed = maxBooksAllowed;
    }

    @Override
    public boolean canBorrowCopy(String memberId) {

        Set<Loan> loans = loanRepository.getLoansByMemberId(memberId);
        Set<Fine> finesForUser = fineRepository.getFinesForUser(memberId);

        Set<Loan> activeLoans = loans.stream()
                .filter(loan -> loan.getDueAt() <= System.currentTimeMillis() && loan.getReturnedAt() == 0)
                .collect(Collectors.toSet());

        Set<Fine> unpaidFines = finesForUser.stream()
                .filter(fine -> fine.getFineStatus().equals(FineStatus.UNPAID))
                .collect(Collectors.toSet());

        if (activeLoans.size()>maxBooksAllowed || !unpaidFines.isEmpty()){
            throw new IllegalStateException("max allowed loans limit reached or unpaid fines present");
        }

        return true;
    }
}
