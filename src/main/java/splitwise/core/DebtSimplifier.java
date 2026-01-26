package splitwise.core;

import java.util.Map;

public interface DebtSimplifier {

    Map<String, Map<String, Double>> simplifyDebt(Map<String, Map<String, Double>> balanceMap);
}
