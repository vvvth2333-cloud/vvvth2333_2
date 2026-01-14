package Chapter15.Hashmap;

public class MemberHashMapMain_06 {

    public static void main(String[] args) {

        MemberHashMap memberHashMap = new MemberHashMap();

        memberHashMap.addMember(new Member(1001, "이수정"));
        memberHashMap.addMember(new Member(1002, "박진영"));
        memberHashMap.addMember(new Member(1003, "김우진"));

        Member memberJung = new Member(1004, "정하나");
        memberHashMap.addMember(memberJung);

        memberHashMap.showAIIMember();

        memberHashMap.addMember(1002); // 삭제
        memberHashMap.addMember(new Member(1003, "김우진")); // 중복
        memberHashMap.showAIIMember();
    }
}
