package Chapter11;

public class FunInterMain_07 { 
	//추상 메서드가 딱 하나만 있는 인터페이스
    //검사(재물조사)를 할 예정이나 어느 부서의 물자를 조사할지는 모름
	
	public void test() {
		
		new FunInter() {
			
			@Override
			public void printData() {
				System.out.println("목요일!!");
				
			}
		}.printData();
		
	}
	
	public static void main(String[] args) {
		FunInterMain_07 funinter = new FunInterMain_07();
		funinter.test();

		
	}

}
