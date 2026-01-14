package Chapter13;

public class GenericContainerMain04 {

	public static void main(String[] args) {
		// 문자열 아이템을 저장하는 객체(stringContainer)
		
		GenericContainer<String> stringContainer= new GenericContainer<String>(5);
		
		stringContainer.addItem("Apple");
		stringContainer.addItem("Banana");
		stringContainer.addItem("Orange");
		stringContainer.printItems();
		
		GenericContainer<Integer> integerContainer=new GenericContainer<Integer>(5);
		integerContainer.addItem(10);
		integerContainer.addItem(20);
		integerContainer.addItem(30);
		integerContainer.printItems();
		
		Integer[] intArray = { 1, 2, 3, 4, 5 };
		System.out.println("Sum of int array: " + integerContainer.sum(intArray));
		
		GenericContainer<Double> doubleContainer=new GenericContainer<Double>(5);
		doubleContainer.addItem(10.1);
		doubleContainer.addItem(20.2);
		doubleContainer.addItem(30.3);
		doubleContainer.printItems();
		
		Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4, 5.5 };
		System.out.println("Double of int array: " + integerContainer.sum(intArray));
		
	}

}
