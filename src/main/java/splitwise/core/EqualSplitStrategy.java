package splitwise.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy{


    @Override
    public Map<String, Double> calculateSplit(double amountPaid, List<String> userIds, Map<String, Double> splits) {
        Map<String, Double> splitMap = new HashMap<>();
        double amountPerUser = amountPaid/userIds.size();
        for (String user: userIds){
            splitMap.put(user, amountPerUser);
        }
        return splitMap;
    }
}
