package LibraryManagement;

public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }

    public void addMembers(Member member){
        memberRepository.addMember(member);
    }

    public Member getMemberId(String id){
        return memberRepository.getMemberById(id);
    }
}
