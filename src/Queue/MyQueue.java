package Queue;

import java.util.HashSet;
import java.util.Set;

public class MyQueue {

	//HashSet 공간을 이용해서 멤버 정보를 관리
	private Set<Enqueue> members;

	//생성자를 통해서 객체의 메모리 확보
	public MyQueue() {
		members=new HashSet<Enqueue>();	
}
	
	public void addMember(Enqueue member) {
		if(members.add(member)) {
			
			System.out.println(member.getMemberName()+"님의 회원가입 완료");
		}else {
			System.out.println(member.getMemberName()+"은(는) 이미 존재하는 회원입니다.");
			
		}
	}//addMember
	
	//출력
	public void showAIIMember() {
		
		for(Enqueue member:members) {
			System.out.println(member);
		}//showAIIMember
	}
	
}

