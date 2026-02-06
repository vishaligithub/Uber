package LibraryManagement;

public interface LoanPeriodPolicy {

    long calculateLoanPeriod(long borrowedAt);
}
