package Chapter12.Clone;

public class ObjectCloneMain_02 {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Circle circle = new Circle(10, 20, 30);
		Circle circlecopy = (Circle)circle.clone();
		
//		String str = new String("H");
		
		
		System.out.println(circle);
		System.out.println(circlecopy);
		
		//hash코드값
		System.out.println(System.identityHashCode(circle));
		System.out.println(System.identityHashCode(circlecopy));
//		System.out.println(str);
	}

}
