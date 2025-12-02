package paymentGateway.core;

import paymentGateway.model.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PhonePeUpiProviderClient implements UpiProviderClient{

    private static final Map<String, PaymentStatus> txnMap = new ConcurrentHashMap<>();
    private final Random random = new Random();

    @Override
    public UpiPaymentResult initiatePayment(PaymentRequest request) {
        String txnId = UUID.randomUUID().toString();
        txnMap.put(txnId, pickRandomStatus());
        return new UpiPaymentResult(request, pickRandomStatus(),txnId );
    }

    @Override
    public UpiTransactionStatusResponse checkTransactionStatus(String providerTxnId) {
        return  new UpiTransactionStatusResponse(providerTxnId,txnMap.get(providerTxnId));
    }

    private PaymentStatus pickRandomStatus() {
        int num = random.nextInt(100);
        return PaymentStatus.PENDING;
//        if (num < 50) return PaymentStatus.PENDING;  // 50%
//        if (num < 80) return PaymentStatus.SUCCESS;  // next 30%
//        return PaymentStatus.FAILED;                 // final 20%
    }
}
