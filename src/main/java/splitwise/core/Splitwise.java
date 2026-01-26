package splitwise.core;

import splitwise.model.Expense;
import splitwise.model.User;
import splitwise.repo.GroupRepository;

import java.util.List;
import java.util.Map;

public class Splitwise {

    private final GroupManager groupManager;

    public Splitwise(GroupRepository groupRepository, DebtSimplifier debtSimplifier){
        this.groupManager = new GroupManager(groupRepository, debtSimplifier);
    }

    public void createGrp(String id, String name, List<User> users){
        groupManager.createGroup(id, name, users);
    }

    public void addMemberToGrp(User user, String grpId){
        groupManager.addMemberToAGrp(user, grpId);
    }

    public void addExpense(Expense expense, SplitType splitType, Map<String, Double> splits){
        Map<String, Double> split = SplitFactory.getStrategy(splitType)
                .calculateSplit(expense.getAmountPaid(), expense.getUsersList(), splits);
        System.out.println("split "+split + " and paid by "+expense.getPaidBy());
        expense.setParticipants(split);
        groupManager.addExpense(expense);
    }

    public void showGrpBalance(String grpId){
        groupManager.showGrpBalance(grpId);
    }

    public void simplifyGrpBalanceMap(String grpId){
        groupManager.simplifyGrpBalanceMap(grpId);
    }

    public void settlePayment(String fromId, String toUserId, double amount, String grpId){
        groupManager.settleAmount(fromId,toUserId,amount,grpId);
    }

    public void removeMemFromGrp(String userId, String grpId){
        groupManager.removeMemberFromGrp(userId, grpId);
    }



}
