package splitwise.core;

import splitwise.model.Expense;
import splitwise.model.Group;
import splitwise.model.User;
import splitwise.repo.GroupRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupManager {

    private final GroupRepository groupRepository;
    private final DebtSimplifier debtSimplifier;

    public GroupManager(GroupRepository groupRepository, DebtSimplifier debtSimplifier){
        this.groupRepository = groupRepository;
        this.debtSimplifier = debtSimplifier;
    }

    public void createGroup(String id, String name, List<User> users){
        Group group = new Group(id, name, users);
        for (User user : users){
            group.getBalanceMap().put(user.getId(), new HashMap<>());
        }
        groupRepository.addGroup(group);
    }

    public void addMemberToAGrp(User user, String grpId){
        Group group = groupRepository.getGroup(grpId);
        if (group!=null){
            group.getUsers().add(user);
            group.getBalanceMap().put(user.getId(), new HashMap<>());
            groupRepository.addGroup(group);
        }
    }

    public void  addExpense(Expense expense){
        Group group = groupRepository.getGroup(expense.getGroupId());
        if (group !=null){
            group.getExpenseMap().put(expense.getId(), expense);
            expense.getParticipants().forEach((userId, amount) -> {
                if (!userId.equalsIgnoreCase(expense.getPaidBy())){
                    updateBalanceMap(expense.getPaidBy(), userId, amount, group.getBalanceMap());
                }
            });
        }
    }

    public void updateBalanceMap(String fromUserID, String toUserId, double amount, Map<String, Map<String, Double>> groupBalanceMap){
        groupBalanceMap.get(fromUserID).put(toUserId, groupBalanceMap.get(fromUserID).getOrDefault(toUserId, 0.0)+amount);
        groupBalanceMap.get(toUserId).put(fromUserID, groupBalanceMap.get(toUserId).getOrDefault(fromUserID, 0.0)-amount);

        if (Math.abs(groupBalanceMap.get(fromUserID).get(toUserId))<0.01){
            groupBalanceMap.get(fromUserID).remove(toUserId);
        }
        if (Math.abs(groupBalanceMap.get(toUserId).get(fromUserID))<0.01){
            groupBalanceMap.get(toUserId).remove(fromUserID);
        }
    }

    public void showGrpBalance(String grpId){
        Group group = groupRepository.getGroup(grpId);
        if (group!=null){
            Map<String, Map<String, Double>> balanceMap = group.getBalanceMap();
            for (Map.Entry<String, Map<String, Double>> entry : balanceMap.entrySet()){
                String memberId = entry.getKey();
                Map<String, Double> balances = entry.getValue();
                System.out.println(memberId + " balances ");
                for (Map.Entry<String, Double> balance : balances.entrySet()){
                    System.out.println(memberId + " has to get "+ balance.getValue() + " from "+balance.getKey());
                }
            }
            System.out.println("========end==========");
        }
    }

    public void simplifyGrpBalanceMap(String grpId){
        Group group = groupRepository.getGroup(grpId);
        if (group!=null){
            Map<String, Map<String, Double>> simplifyDebt = debtSimplifier.simplifyDebt(group.getBalanceMap());
            group.setBalanceMap(simplifyDebt);
            groupRepository.addGroup(group);
        }
    }

    public void settleAmount(String fromUserId, String toUserId, double amount, String grpId){
        Group group = groupRepository.getGroup(grpId);
        if (group!=null){
            updateBalanceMap(fromUserId, toUserId, amount, group.getBalanceMap());
        }
    }

    public void removeMemberFromGrp(String userId, String grpId){
        Group group = groupRepository.getGroup(grpId);
        if (group!=null){
            Map<String, Map<String, Double>> balanceMap = group.getBalanceMap();
            for (Map.Entry<String, Map<String, Double>> entry: balanceMap.entrySet()){
                if (entry.getKey().equalsIgnoreCase(userId) && !entry.getValue().isEmpty()){
                    System.out.printf("member  cannot be removed as others owe him amount");
                    return;
                }
                if (entry.getValue().get(userId)!=null){
                    System.out.printf("member  cannot be removed as he owes amount to other people");
                    return;
                }
            }
        }
    }

}
