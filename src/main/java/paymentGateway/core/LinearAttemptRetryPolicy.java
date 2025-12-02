package paymentGateway.core;

import lombok.AllArgsConstructor;
import lombok.Data;
import paymentGateway.exception.*;

import java.util.concurrent.Callable;

@Data
@AllArgsConstructor
public class LinearAttemptRetryPolicy implements RetryPolicy{

    private int maxAttempts;
    private long baseDelayMillis;


    @Override
    public <T> T execute(Callable<T> action) throws Exception {
        int attempt = 0;

        while (true){
            try {
                return action.call();
            }catch (Exception e){
                attempt++;
                ProviderErrorCategory category = ExceptionClassifier.classifyException(e);
                RetryAction retryAction = RetryDecisionMatrix.resolve(category);
                if (!isRetryable(retryAction,attempt))
                    throw e;
                sleep(attempt);
            }
        }
    }

    private void sleep(int attempt){
        try {
            Thread.sleep((long) (baseDelayMillis * Math.pow(2,attempt)));
        }catch (InterruptedException ignored){}
    }

    private boolean isRetryable(RetryAction retryAction, int attempt){
        return  retryAction == RetryAction.RETRYABLE && attempt<maxAttempts;
    }
}
