package Chapter11;

import java.util.Scanner;

public class EnumMain_08 { //게임 버튼 만드는 개념. 시작, 중지, 종료

	public enum Item {
		Start, Pause, Exit
	}
	
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		while(true) {
		System.out.print("숫자를 입력하세요[0:게임시작, 1:일시정지, 2:게임종료] :  ");

		int n = scan.nextInt(); //0,1,2
		
		Item start=Item.Start;
		Item Pause=Item.Pause;
		Item Exit=Item.Exit;
		
		if(n == start.ordinal()) {
			System.out.println("게임을 시작함");
		}else if(n==Pause.ordinal()){
			System.out.println("게임을 정지함");
		}else if(n==Exit.ordinal()){
			System.out.println("게임을 종료함");
			return;
		}else {
			System.out.println("서비스 지원이 없는 번호입니다.");
		}
	}
	}
}
