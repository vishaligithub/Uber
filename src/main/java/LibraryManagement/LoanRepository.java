package LibraryManagement;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class LoanRepository {

    private final Map<String, Loan> loanMapByCopyId = new ConcurrentHashMap<>();
    private final Map<String, Set<Loan>> loanByMemberId = new ConcurrentHashMap<>();

    public void addLoan(Loan loan){
        loanMapByCopyId.put(loan.getBookCopyId(), loan);
        loanByMemberId.computeIfAbsent(loan.getMemberId(), k -> new HashSet<>()).add(loan);
    }

    public Loan getLoanByCopyId(String copyId){
        return loanMapByCopyId.getOrDefault(copyId, null);
    }

    public Set<Loan> getLoansByMemberId(String memberId){
        return loanByMemberId.getOrDefault(memberId, new HashSet<>());
    }

    public void clearLoan(String copyId, String memberId){
        Loan loan = loanMapByCopyId.getOrDefault(copyId, null);
        if (loan!=null){
            loanMapByCopyId.remove(copyId);
            loanByMemberId.getOrDefault(memberId, new HashSet<>()).remove(loan);
        }

    }
}
