package Chapter14.treeset;

public class ExceptionMain_03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		class ExceptionMain_01 {

			public static void main(String[] args) {
				// TODO Auto-generated method stub

				String[] sarr = {"soldesk", "developer", "course"};
				
				for(int i=0;i<sarr.length;i++) {
				
					try {
						System.out.println(sarr[i]);
					}catch (Exception e) {
						System.out.println("예외발생");
						System.out.println(e.getMessage());
					}finally { //에러 무시하고 실행
						System.out.println("무조건 실행");
					}
				}
				System.out.println("program end!");
			}

		}

	}

}
