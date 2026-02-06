package LibraryManagement;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class FineRepository {

    private final Map<String, Set<Fine>> memberToFineMap = new ConcurrentHashMap<>();

    public void addFine(Fine fine){
        memberToFineMap.computeIfAbsent(fine.getMemberId(), t -> new HashSet<>()).add(fine);
    }

    public Set<Fine> getFinesForUser(String userId){
        return memberToFineMap.getOrDefault(userId, new HashSet<>());
    }
}
