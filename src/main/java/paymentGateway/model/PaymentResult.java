package paymentGateway.model;

import lombok.Data;

@Data
public class PaymentResult {

    private String id;
    private String merchantId;
    private String orderId;
    private String userId;

    private PaymentMethodDetails paymentMethodDetails;
    private PaymentStatus paymentStatus;
    private String paymentProviderTxnId;

    private double amount;
    private String currency;

    private String failedReason;
    private String failureCode;

    private long createdAt;
    private long updatedAt;

    public PaymentResult(PaymentRequest request, PaymentStatus status, String paymentProviderTxnId){
        this.merchantId = request.getMerchantId();
        this.orderId = request.getOrderId();
        this.userId = request.getUserId();
        this.paymentMethodDetails= request.getPaymentMethodDetails();
        this.paymentStatus = status;
        this.paymentProviderTxnId = paymentProviderTxnId;
        this.amount = request.getAmount();
        this.currency = request.getCurrency();

    }

    public PaymentResult(Payment payment){
        this.merchantId = payment.getMerchantId();
        this.orderId = payment.getOrderId();
        this.userId = payment.getUserId();
        this.paymentMethodDetails = payment.getPaymentMethodDetails();
        this.paymentStatus = payment.getPaymentStatus();
        this.amount = payment.getAmount();
        this.currency = payment.getCurrency();
        this.paymentProviderTxnId = payment.getPaymentProviderTxnId();
    }

    public PaymentResult(PaymentRequest request, String failedReason, String failureCode){
        this.merchantId = request.getMerchantId();
        this.orderId = request.getOrderId();
        this.userId = request.getUserId();
        this.paymentMethodDetails = request.getPaymentMethodDetails();
        this.paymentStatus = PaymentStatus.FAILED;
        this.amount = request.getAmount();
        this.currency = request.getCurrency();
        this.failedReason = failedReason;
        this.failureCode = failureCode;
    }

}
