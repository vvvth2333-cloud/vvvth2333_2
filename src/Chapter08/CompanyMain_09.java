package Chapter08;

public class CompanyMain_09 {

	public static void main(String[] args) {
		        // 1. 첫 번째 직원 객체 생성
		        Employee emp1 = new Employee("김상수", 3500);
		        // 메서드 사용
		        emp1.getInfo();  // 정보 출력
		        emp1.work();     // 일하기
		        
		        System.out.println("----------------------");
		        
		            // Manager 객체 생성 후 메서드 사용
		            Manager manager1 = new Manager("박병호", 5000, "영업");
		            
		            // manager 객체 생성 후 메서드 사용
		            manager1.getInfo();  // 부모 클래스 메서드
		            manager1.work();     // 오버라이드된 메서드
		            manager1.approveLeave("김상수");
		            
		            System.out.println("----------------------");
		            
		            System.out.println();
		            Employee emp2=new Manager("손아섭", 5500, "개발");
		            emp2.work();
		            emp2.getInfo();
		            
		            
	}
	}
