package Chapter08;

//상속 키워드: extends
public class Berry extends Fruit{

	private String name; //계절과일
	private String size; //계절과일
	
	//초기화 메서드
	public void Set2(String a, String b) {
			name=a;
			size=b;
	}
	
	//출력
		public void Disp2() {
			System.out.println("과일이름: " + name);
			System.out.println("크기: " + size);
}
}
