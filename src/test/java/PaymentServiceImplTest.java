import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import paymentGateway.core.PaymentProcessor;
import paymentGateway.core.PaymentProcessorFactory;
import paymentGateway.model.*;
import paymentGateway.repository.IdempotencyKeyStoreRepository;
import paymentGateway.repository.InMemoryIdempotencyKeyStoreRepository;
import paymentGateway.repository.InMemoryPaymentRepository;
import paymentGateway.repository.PaymentsRepository;
import paymentGateway.service.PaymentService;
import paymentGateway.service.PaymentServiceImpl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceImplTest {

//    private PaymentsRepository paymentRepository;
//    private IdempotencyKeyStoreRepository idempotencyKeyStoreRepository;
//    private PaymentService paymentService;
//    @Mock
//    private PaymentProcessorFactory factory;
//
//    @Mock
//    private PaymentProcessor processor;
//
//    @BeforeEach
//    void setup() {
//        paymentRepository = new InMemoryPaymentRepository();
//        idempotencyKeyStoreRepository = new InMemoryIdempotencyKeyStoreRepository();
//
//        // Inject mock into PaymentServiceImpl
//
//
//        // mock behavior
//        when(factory.getProcessor(any())).thenReturn(processor);
//
//        paymentService = new PaymentServiceImpl(
//                paymentRepository,
//                idempotencyKeyStoreRepository,
//                factory);
//    }
//
//    @Test
//    void testPaymentSuccessFlow(){
//        PaymentRequest request = buildSampleRequest();
//
//        PaymentResult result = paymentService.createPayment(request);
//        Assertions.assertEquals(PaymentStatus.SUCCESS, result.getPaymentStatus());
//    }
//
//    @Test
//    void testIdempotency(){
//        PaymentRequest request = buildSampleRequest();
//
//        PaymentResult result1 = paymentService.createPayment(request);
//        System.out.println(result1);
//        PaymentResult result2 = paymentService.createPayment(request);
//        System.out.println(result2);
//
//        Assertions.assertEquals(result2.getPaymentProviderTxnId(), result1.getPaymentProviderTxnId(),
//                "Same request must return same payment due to Idempotency");
//
//    }
//
////    @Test
//    void testPaymentFailureFlow(){
//        PaymentRequest request = buildSampleRequest();
////        when(paymentProcessor.process(request)).thenReturn(new PaymentResult(request,"UPI-ERR","Wrong PIN"));
//        PaymentResult result = paymentService.createPayment(request);
//        Assertions.assertEquals(PaymentStatus.SUCCESS, result.getPaymentStatus());
//    }
//
//
//    public static PaymentRequest buildSampleRequest(){
//        PaymentMethodDetails upiPaymentMethodDetails = new UpiPaymentMethodDetails(UPIClient.PHONEPE, "vishalireddy@axl","food");
//        return new PaymentRequest("Zomato","order1","user1",
//                PaymentMethod.UPI,30.0,"INR",upiPaymentMethodDetails);
//
//    }
}
