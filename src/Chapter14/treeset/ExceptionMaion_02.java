package Chapter14.treeset;

public class ExceptionMaion_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int var =50;
		int data =0;
		
		try {
			System.out.println(var/data);
		} catch (NumberFormatException | ArithemeticException nae) {
			System.out.println("0이 아닌 숫자로만 입력하세요");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		
	}

}
