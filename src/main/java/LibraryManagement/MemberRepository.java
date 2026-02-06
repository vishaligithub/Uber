package LibraryManagement;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MemberRepository {
    private final Map<String, Member> memberMap = new ConcurrentHashMap<>();

    public void addMember(Member member){
        memberMap.put(member.getId(), member);
    }

    public Member getMemberById(String id){
        return memberMap.getOrDefault(id, null);
    }
}
