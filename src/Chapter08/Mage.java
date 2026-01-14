package Chapter08;

public class Mage extends Character{

	 /** Character 클래스를 상속받는 Mage 클래스를 생성하시오.
	 * attack() 메서드를 오버라이딩하시오.
	 * 공격력 계산식: power * 3 */
	
	@Override
	public int attack(int power) {
		return power*3;
	}

}
