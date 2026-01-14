package Chapter08;

public class ApplianceMain {

	public static void main(String[] args) {
		
		Appliance tv=new TV("Samsung");
		Appliance washer=new Washer("LG");
		tv.turnOn();
		System.out.println("-----------");
		washer.turnOn();
		
		System.out.println("-----------");
		Appliance[] list=new Appliance[3];
		list[0] = new Washer("LG");
		list[1] = new TV("Samsungu");
		list[2] = new Washer("Daewoo");
		
		for(Appliance a:list) {
			a.turnOff();
		}
		
	}

}
