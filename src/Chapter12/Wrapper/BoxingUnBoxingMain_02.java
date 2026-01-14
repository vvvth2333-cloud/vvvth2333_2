package Chapter12.Wrapper;

public class BoxingUnBoxingMain_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer obj1 = new Integer(100);
		Integer obj2 = new Integer(200);
		Integer obj3 = Integer.valueOf(300);
		int total1=obj1+obj2;
		int total2=obj2+obj3;
		
		System.out.println("Integer total1: "+total1);
		System.out.println("Integer total2: "+total2);
		
		Integer obj=100;
		System.out.println("value: "+obj.intValue()); //언박싱
		
		int value1=obj1.intValue();
		int value2=obj1.intValue();
		int value3=obj1.intValue();
		
		Integer total3=obj1+obj2;
		Integer total4=obj2+obj3;
		
		System.out.println("Integer total3: "+total3 );
		System.out.println("Integer total4: "+total4 );
		
	}

}
