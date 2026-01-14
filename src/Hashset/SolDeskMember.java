package Hashset;

public class SolDeskMember {

	private int memberId;
	private String memberName;
	
	public SolDeskMember() {
	}
//string
	public SolDeskMember(int memberId, String memberName) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
	}

	public int getMemberId() {
		return memberId;
	}
//getter setter
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return memberId;
	}
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		if(!(obj instanceof SolDeskMember)) return false;
		
			SolDeskMember member=(SolDeskMember)obj;
			return this.memberId==member.memberId; 
		}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return memberName + "회원님의 아이디는" + memberId + "입니다";
	}
	
	
}
	
