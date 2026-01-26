package splitwise.core;

import java.util.*;

public class GreedyDebtSimplifier implements DebtSimplifier{

    @Override
    public  Map<String, Map<String, Double>> simplifyDebt(Map<String, Map<String, Double>> balanceMap) {

        Map<String, Double> netAmount = new HashMap<>();
        for (Map.Entry<String, Map<String, Double>> entry : balanceMap.entrySet()){
            String creditor = entry.getKey();
            for (Map.Entry<String, Double> balance : entry.getValue().entrySet()){
                netAmount.put(creditor, netAmount.getOrDefault(creditor, 0.0)+ balance.getValue());
            }
        }
        System.out.println("netAmount "+netAmount);

        List<Map.Entry<String, Double>> debitorList = new ArrayList<>();
        List<Map.Entry<String, Double>> creditorList = new ArrayList<>();

        Map<String, Map<String, Double>> bMap = new HashMap<>();

        for (Map.Entry<String, Double> entry : netAmount.entrySet()){
            if (entry.getValue()<0.01){
                debitorList.add(new AbstractMap.SimpleEntry<>(entry.getKey(), -entry.getValue()));
                bMap.put(entry.getKey(), new HashMap<>());
            }else {
                bMap.put(entry.getKey(), new HashMap<>());
                creditorList.add(new AbstractMap.SimpleEntry<>(entry.getKey(), entry.getValue()));
            }
        }

        System.out.println("debitorList  "+debitorList);
        System.out.println("creditorList "+ creditorList);
        System.out.println("bMap "+bMap);

        debitorList.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
        creditorList.sort((a,b) -> Double.compare(b.getValue(), a.getValue()));

        int i = 0;
        int j = 0;

        System.out.println("debitorList after sort "+debitorList);
        System.out.println("creditorList after sort "+ creditorList);


        while (i < creditorList.size() && j < debitorList.size()){
            String creditorID = creditorList.get(i).getKey();
            String debitorId = debitorList.get(j).getKey();
            double minSettlement = Math.min(creditorList.get(i).getValue(), debitorList.get(j).getValue());
            bMap.get(creditorID).put(debitorId, minSettlement);
            bMap.get(debitorId).put(creditorID, -minSettlement);

            creditorList.get(i).setValue(creditorList.get(i).getValue()-minSettlement);
            debitorList.get(j).setValue(debitorList.get(j).getValue()-minSettlement);

            if (creditorList.get(i).getValue()<0.01){
                i++;
            }
            if (debitorList.get(j).getValue()<0.01){
                j++;
            }
        }
        return bMap;
    }
}
