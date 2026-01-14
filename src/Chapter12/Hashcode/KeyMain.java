package Chapter12.Hashcode;

public class KeyMain {

	public static void main(String[] args) {
		
     Key hashkey=new Key(1);
     Key hashkey2=new Key(1);
     Key hashkey3=new Key("김자바");
     Key hashkey4=new Key("김자바");
     
     System.out.println(hashkey);
     System.out.println(hashkey2);
     System.out.println(hashkey3);
     System.out.println(hashkey4);
     
     //
     if(hashkey.equals(hashkey2)) {
    	 System.out.println("True");
     }else {
    	 System.out.println("False");
     }
		
	}

}
