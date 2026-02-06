package LibraryManagement;


import java.util.Set;

public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository){
        this.loanRepository = loanRepository;
    }

    public void  saveLoans(Loan loan){
        loanRepository.addLoan(loan);
    }

    public Loan getLoanByCopyId(String copyId){
        return loanRepository.getLoanByCopyId(copyId);
    }

    public void clearLoan(Loan loan){
        loanRepository.clearLoan(loan.getBookCopyId(), loan.getMemberId());
    }

    public Set<Loan> getLoansByUserId(String memberId){
        return loanRepository.getLoansByMemberId(memberId);

    }
}

