package LibraryManagement;

import java.util.concurrent.TimeUnit;

public class StandardFinePolicy implements FinePolicy{

    private final int finePerMin;
    private final int jumpPeriodInMin;

    public StandardFinePolicy(int finePerMin, int jumpPeriodInMin){
        this.finePerMin = finePerMin;
        this.jumpPeriodInMin = jumpPeriodInMin;
    }
    @Override
    public double calculateFine(Loan loan) {
        long elapsedMillis =  System.currentTimeMillis() - loan.getDueAt();
        long elapsedMinutes = TimeUnit.MILLISECONDS.toMinutes(elapsedMillis);
        if (elapsedMinutes<=jumpPeriodInMin)
            return 0;
        return elapsedMinutes * finePerMin;
    }
}
