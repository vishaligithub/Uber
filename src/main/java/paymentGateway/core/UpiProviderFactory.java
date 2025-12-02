package paymentGateway.core;

import paymentGateway.model.UPIClient;

public class UpiProviderFactory {

    private final RetryPolicy retryPolicy;

    public UpiProviderFactory(RetryPolicy retryPolicy){
        this.retryPolicy = retryPolicy;
    }
    private static UpiProviderFactory instance;


    public static UpiProviderFactory initialize(RetryPolicy retryPolicy){
        instance = new UpiProviderFactory(retryPolicy);
        return instance;
    }

    public static UpiProviderFactory getInstance(){
        return instance;
    }

    public  RetryableUpiProviderClient getRetriableProviderClient(UPIClient upiClient){
        switch (upiClient){
            case PHONEPE -> {
                return new RetryableUpiProviderClient(new PhonePeUpiProviderClient(),retryPolicy);
            }
            default ->
            {
                return null;
            }
        }

    }
}
