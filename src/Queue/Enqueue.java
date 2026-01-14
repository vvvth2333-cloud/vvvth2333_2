package Queue;

public class Enqueue {

	private String memberName;
	
	public Enqueue() {
	}
//string
	public Enqueue(String memberName) {
		super();
		this.memberName = memberName;
	}

//getter setter
	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	
	}
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		if(!(obj instanceof Enqueue)) return false;
		
			Enqueue member=(Enqueue)obj;
			return this.memberName==member.memberName; 
		}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return  "회원님의 아이디는" + memberName + "입니다";
	}
	
	
}
	
