package Chapter08;

public class ChildMain_06 {

	public static void main(String[] args) {
		
		Child child =new Child();
		
		child.method1(); //pa
		child.method2(); //ch
		child.method3(); //ch
		System.out.println();
		
		Parent parent1 = child;
		parent1.method1();//pa
		parent1.method2();//ch
		System.out.println();
		
		Parent parent2=new Parent();
		parent2.method1();//pa
		parent2.method2();//pa
		

	}

}
