package paymentGateway.service;

import paymentGateway.core.PaymentProcessor;
import paymentGateway.core.PaymentProcessorFactory;
import paymentGateway.exception.PaymentServiceException;
import paymentGateway.model.*;
import paymentGateway.repository.IdempotencyKeyStoreRepository;
import paymentGateway.repository.PaymentsRepository;

import java.util.Optional;

public class PaymentServiceImpl implements PaymentService{

    private final PaymentsRepository paymentsRepository;
    private final IdempotencyKeyStoreRepository idempotencyKeyStoreRepository;
    private final PaymentProcessorFactory processorFactory;

    public PaymentServiceImpl(PaymentsRepository paymentsRepository, IdempotencyKeyStoreRepository idempotencyKeyStoreRepository,
                              PaymentProcessorFactory processorFactory){
        this.paymentsRepository = paymentsRepository;
        this.idempotencyKeyStoreRepository = idempotencyKeyStoreRepository;
        this.processorFactory = processorFactory;
    }

    @Override
    public PaymentResult createPayment(PaymentRequest request) throws Exception {


        //idempotency check
        String idempotencyKey = request.getMerchantId()+request.getOrderId();
        Optional<Payment> existingPayment = idempotencyKeyStoreRepository.getPaymentIdForKey(idempotencyKey);
        if (existingPayment.isPresent()){
            return new PaymentResult(existingPayment.get());
        }

        validatePaymentRequest(request);
        Payment payment = createPaymentDTO(request);

        paymentsRepository.save(payment);

        idempotencyKeyStoreRepository.store(idempotencyKey, payment);

        PaymentProcessor processor = processorFactory.getProcessor(request.getPaymentMethodDetails());
        PaymentResult result = processor.process(request);
        result.setId(payment.getId());
        result.setCreatedAt(payment.getCreatedAt());
        result.setUserId(request.getUserId());
        result.setUpdatedAt(System.currentTimeMillis());
        if (result.getPaymentStatus().equals(PaymentStatus.SUCCESS)){
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            payment.setPaymentProviderTxnId(result.getPaymentProviderTxnId());
        }else {
            payment.setPaymentStatus(result.getPaymentStatus());
            payment.setFailedReason(result.getFailedReason());
            payment.setFailureCode(result.getFailureCode());
        }
        payment.setPaymentProviderTxnId(result.getPaymentProviderTxnId());
        payment.setUpdatedAt(System.currentTimeMillis());
        paymentsRepository.save(payment);

        return result;

    }

    private boolean validatePaymentRequest(PaymentRequest request){
        //merchant level checks
        //is valid merchant
        //does merchant allow this payment method
        if (request.getAmount()<=0.0){
            throw new PaymentServiceException("INVALID_AMOUNT","Amount must be > 0");
        }
        return true;
    }

    private Payment createPaymentDTO(PaymentRequest request){
        Payment payment = new Payment();
        payment.setId(generatePaymentId());
        payment.setAttemptNo(1);
        payment.setOrderId(request.getOrderId());
        payment.setMerchantId(request.getMerchantId());
        payment.setPaymentMethodDetails(request.getPaymentMethodDetails());
        payment.setPaymentStatus(PaymentStatus.CREATED);
        payment.setCurrency(request.getCurrency());
        payment.setAmount(request.getAmount());
        payment.setCreatedAt(System.currentTimeMillis());
        payment.setUpdatedAt(System.currentTimeMillis());
        return payment;
    }

    private String generatePaymentId(){
        return "PAY_"+System.currentTimeMillis();
    }

}
