package splitwise.core;

import java.util.List;
import java.util.Map;

public interface SplitStrategy {

    Map<String, Double> calculateSplit(double amountPaid, List<String> userIds, Map<String, Double> splits);
}
