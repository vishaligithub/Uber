package paymentGateway;

import paymentGateway.core.PaymentProcessor;
import paymentGateway.core.PaymentProcessorFactory;
import paymentGateway.model.Payment;
import paymentGateway.model.PaymentStatus;
import paymentGateway.model.TransactionStatusResponse;
import paymentGateway.repository.IdempotencyKeyStoreRepository;
import paymentGateway.repository.PaymentsRepository;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PaymentAsyncReconciliationScheduler {

    private final PaymentsRepository paymentsRepository;
    private final ScheduledExecutorService executor;
    private final PaymentProcessorFactory processorFactory;
    private final IdempotencyKeyStoreRepository idempotencyKeyStoreRepository;


    public PaymentAsyncReconciliationScheduler(PaymentsRepository paymentsRepository,
                                               IdempotencyKeyStoreRepository idempotencyKeyStoreRepository,
                                               PaymentProcessorFactory processorFactory){
        this.paymentsRepository = paymentsRepository;
        this.executor = Executors.newSingleThreadScheduledExecutor();
        this.processorFactory = processorFactory;
        this.idempotencyKeyStoreRepository = idempotencyKeyStoreRepository;
    }

    public void start(){
        System.out.println("scheduler started ....");
        executor.scheduleAtFixedRate(this::runTask, 0, 30, TimeUnit.SECONDS);
    }

    private void runTask(){
        try {
            List<Payment> pendingTxns =  paymentsRepository.fetchAllPendingTxns();

            for (Payment payment : pendingTxns){
                process(payment);
            }
        }catch (Exception e){
            System.out.println("Exception while processing pending payment "+e);
        }
    }

    private void process(Payment payment){
        PaymentProcessor processor = processorFactory.getProcessor(payment.getPaymentMethodDetails());
        TransactionStatusResponse response = processor.checkTxnStatus(payment);
        System.out.println(response);
        switch (response.getStatus()){
            case PENDING -> handlePending(payment);
            case SUCCESS -> handleSuccess(payment);
            case FAILED -> handleFailure(payment,response);
        }
    }

    private void handleSuccess(Payment payment){
        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        payment.setUpdatedAt(System.currentTimeMillis());
        paymentsRepository.save(payment);
        idempotencyKeyStoreRepository.store(payment.getMerchantId()+payment.getOrderId(), payment);

    }

    private void handleFailure(Payment payment, TransactionStatusResponse response){
        payment.setPaymentStatus(PaymentStatus.FAILED);
        payment.setFailureCode(response.getFailureCode());
        payment.setFailedReason(response.getFailureReason());
        payment.setUpdatedAt(System.currentTimeMillis());
        paymentsRepository.save(payment);
        idempotencyKeyStoreRepository.store(payment.getMerchantId()+payment.getOrderId(), payment);
    }

    private void handlePending(Payment payment){
        int maxRetryCount = 3;
        System.out.println("payment "+payment.toString());
        if (payment.getAttemptNo()+1 >= maxRetryCount){
            payment.setPaymentStatus(PaymentStatus.EXPIRED);
            payment.setUpdatedAt(System.currentTimeMillis());
            paymentsRepository.save(payment);
            idempotencyKeyStoreRepository.store(payment.getMerchantId()+payment.getOrderId(), payment);
        }else {
            payment.setAttemptNo(payment.getAttemptNo()+1);
            payment.setUpdatedAt(System.currentTimeMillis());
            paymentsRepository.save(payment);
            idempotencyKeyStoreRepository.store(payment.getMerchantId()+payment.getOrderId(), payment);
        }
    }

}
