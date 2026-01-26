package splitwise;

import splitwise.core.GreedyDebtSimplifier;
import splitwise.core.SplitType;
import splitwise.core.Splitwise;
import splitwise.model.Expense;
import splitwise.model.User;
import splitwise.repo.GroupRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class MainClass {

    public static void main(String[] args) {

        List<User> users = new ArrayList<>();
        User user1 = new User("user1", "vishali", new HashMap<>());
        User user2 = new User("user2", "shubham", new HashMap<>());
        User user3 = new User("user3", "vishesh", new HashMap<>());
        User user4 = new User("user4", "tarang", new HashMap<>());
        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);

        Splitwise splitwise = new Splitwise(new GroupRepository(), new GreedyDebtSimplifier());

        String grpId = "grp1";
        splitwise.createGrp(grpId,"grpRussia", users);

        List<String> groupMembers = Arrays.asList(user1.getId(), user2.getId(), user3.getId(), user4.getId());
        Expense dinner = new Expense("expense1","dinner", grpId, groupMembers, user2.getId(),800);
        splitwise.addExpense(dinner, SplitType.EQUAL, new HashMap<>());

        splitwise.showGrpBalance(grpId);

        List<String> lunchMem = Arrays.asList(user2.getId(), user3.getId(), user4.getId());
        Expense lunchE = new Expense("expense2","lunch", grpId, lunchMem, user3.getId(),600);
        splitwise.addExpense(lunchE, SplitType.EQUAL, new HashMap<>());

        splitwise.showGrpBalance(grpId);

        splitwise.simplifyGrpBalanceMap(grpId);

        splitwise.showGrpBalance(grpId);

    }
}
