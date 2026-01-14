package Chapter12.String;

public class StringObjectMain_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringObject v1 =new StringObject();
		v1.setVlaue(v1);
		
		System.out.println(v1.getVlaue());
		
		StringObject v2 = new StringObject();
		//autoboxing
		//Integer v2 = new Integer(100);
		v2.setVlaue(100);
		System.out.println(v2.getVlaue());
		
		//--------------------------------
		int i=(int)v2.getVlaue();
		System.out.println(i+2);
	}

}
