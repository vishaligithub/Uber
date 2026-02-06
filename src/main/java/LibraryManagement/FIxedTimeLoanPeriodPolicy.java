package LibraryManagement;

public class FIxedTimeLoanPeriodPolicy implements LoanPeriodPolicy{

    private final int fixedTimeInMins;

    public FIxedTimeLoanPeriodPolicy(int fixedTimeInMins){
        this.fixedTimeInMins = fixedTimeInMins;
    }

    @Override
    public long calculateLoanPeriod(long borrowedAt) {
        borrowedAt += (long) fixedTimeInMins *60*1000;
        return borrowedAt;
    }
}
