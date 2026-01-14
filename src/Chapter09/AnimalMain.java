package Chapter09;

public class AnimalMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog dog=new Dog();
		Cat cat=new Cat();
		dog.sound();
		cat.sound();
		
		System.out.println();
		animalSound(new Dog());
		animalSound(new Cat());
	}
	
	//animalSound 메서드 만들어서 사용
	public static void animalSound(Animal a) {
	    a.sound();

	}

}
