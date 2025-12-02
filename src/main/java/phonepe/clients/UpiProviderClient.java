package phonepe.clients;

import phonepe.dto.UpiPaymentRequest;
import phonepe.dto.UpiPaymentResponse;
import phonepe.model.TransactionStatus;

public interface UpiProviderClient {

    boolean verifyMobileNumber(String mobileNumber);
    void fetchLinkedBankAccounts(String mobileNumber);
    String createVpa(String vpa);
    boolean checkVpaExists(String vpa);
    boolean validatePin(UpiPaymentRequest request);
    double getBalance(String vpa);
    UpiPaymentResponse initiatePayment(UpiPaymentRequest request);
    TransactionStatus checkTransactionStatus(String txnId);

}
