package Chapter09;

public class GameCharacterMain_06 {

	public static void main(String[] args) {
		
		  System.out.println("------전사 전투-----");
			Warrior Warrior=new Warrior();
		    
		    Warrior.fight();
		    System.out.println("------마법사 전투------");
		    Wizard Wizard = new Wizard();
		    
		    Wizard.fight();
			
		}
		public static void method(GameCharacter GameCharacter) {
			GameCharacter.atack();
			GameCharacter.useUItimate();
		}

}
