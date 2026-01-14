package Chapter09;

public class Warrior extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("전사 기본공격");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("전사 패시브");
		
	}

	
	
}
