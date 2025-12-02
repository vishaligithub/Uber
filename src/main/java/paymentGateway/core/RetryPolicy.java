package paymentGateway.core;

import java.util.concurrent.Callable;

public interface RetryPolicy {
    <T> T execute(Callable<T> action)throws Exception;
}
