package paymentGateway.exception;

import java.util.Map;

public class ProviderErrorCategoryFactory {

    private static final Map<String, ProviderErrorCategory> categoryMap = Map.ofEntries(
            Map.entry("UPI-500",ProviderErrorCategory.INTERNAL_SERVER_ERROR),
            Map.entry("UPI-503",ProviderErrorCategory.TRANSIENT),
            Map.entry("UPI-408",ProviderErrorCategory.TRANSIENT),
            Map.entry("INVALID_PIN",ProviderErrorCategory.BUSINESS),
            Map.entry("INSUFFICIENT_FUNDS",ProviderErrorCategory.BUSINESS),
            Map.entry("USER_CANCELLED",ProviderErrorCategory.BUSINESS),
            Map.entry("PENDING", ProviderErrorCategory.PENDING),
            Map.entry("UNKNOWN", ProviderErrorCategory.UNKNOWN)
            );

    public static ProviderErrorCategory getCategory(String errorCode){
        return categoryMap.getOrDefault(errorCode, ProviderErrorCategory.UNKNOWN);
    }
}
