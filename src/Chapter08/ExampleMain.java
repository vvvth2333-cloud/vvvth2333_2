package Chapter08;

public class ExampleMain {

	public static void main(String[] args) {
		    int n2 = 20;
		    int n1 = 10;
		    
		    CalPlus calplus =new CalPlus();
		    CalMinus calminus =new CalMinus();
		    
		    	System.out.println("CalPlus: "+calplus.getResult(10,20));
		    	System.out.println("CalMinus: "+calminus.getResult(20,10));
	
	}
}
