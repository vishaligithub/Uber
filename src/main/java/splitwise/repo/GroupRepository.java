package splitwise.repo;

import splitwise.model.Group;

import java.util.HashMap;
import java.util.Map;

public class GroupRepository {

    private Map<String, Group> groupMap = new HashMap<>();

    public void addGroup(Group group){
        groupMap.put(group.getId(), group);
    }

    public Group getGroup(String grpId){
        return groupMap.get(grpId);
    }
}
