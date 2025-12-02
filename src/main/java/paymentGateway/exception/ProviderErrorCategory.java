package paymentGateway.exception;

public enum ProviderErrorCategory {
    TRANSIENT,
    INTERNAL_SERVER_ERROR,
    BUSINESS,
    PENDING,
    UNKNOWN;
}
