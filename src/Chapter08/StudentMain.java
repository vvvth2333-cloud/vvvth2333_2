package Chapter08;

public class StudentMain  {
	
	// 생성자는 클래스 안, main 밖에 위치
	public static void main(String[] args) {
		// main 메서드에서는 객체를 생성하고 사용
		Student student = new Student("홍길동", "123456-1234567", 20241234);
		
		System.out.println("name: "+student.name);
		System.out.println("phone: "+student.phone);
		System.out.println("studentNo: " +student.studentNo);
		
		// 필요한 작업 수행
		// student.someMethod();
	}
}
