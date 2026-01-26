package splitwise.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PercentageSplitStrategy implements SplitStrategy{

    @Override
    public Map<String, Double> calculateSplit(double amountPaid, List<String> userIds, Map<String, Double> splits) {
        Map<String, Double> splitList = new HashMap<>();

        for (String user : userIds){
            double splitPercentage = splits.get(user);
            double amount = amountPaid * (splitPercentage/100);
            splitList.put(user, amount);
        }

        return splitList;
    }
}
