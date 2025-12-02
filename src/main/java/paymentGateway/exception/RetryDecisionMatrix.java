package paymentGateway.exception;

public class RetryDecisionMatrix {

    public static RetryAction resolve(ProviderErrorCategory errorCategory){
        return switch (errorCategory){
            case PENDING -> RetryAction.ASYNC_LATER;
            case TRANSIENT -> RetryAction.RETRYABLE;
            case BUSINESS -> RetryAction.NON_RETRYABLE;
            case INTERNAL_SERVER_ERROR -> RetryAction.RETRYABLE;
            case UNKNOWN -> RetryAction.RETRYABLE;
        };
    }
}
