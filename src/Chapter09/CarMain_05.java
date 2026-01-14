package Chapter09;

public class CarMain_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	    System.out.println("----------자율주행----------");
		Car AICar=new AICar();
	    AICar.run();
	    System.out.println("----사람이 운전하는 자동차-----");
	    Car hiscar = new ManualCar();
	    hiscar.run();
		
	}
	public static void method(Car car) {
		car.run();
	}

}
