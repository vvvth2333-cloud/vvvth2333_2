package Chapter10.MultiInterface;

import java.util.Scanner;

public class SchedulerMain_01 {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner scan = new Scanner(System.in);
		
		while (true) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
			char input = scan.next().toUpperCase().charAt(0);
			int ch = (int) input;
			Scheduler scheduler =null;
			if(ch == 'R' || ch == 'r') {
				scheduler = new RoundRobin();
			} else if(ch == 'L' || ch == 'l') {
				scheduler = new LeastJob();
			} else if(ch == 'P' || ch == 'p') {
				scheduler = new PriorityAllocation();
			} else if(ch == 'S' || ch == 's') {
				System.out.println("------------------");
				break;
			} else {
				System.out.println("잘못된 입력입니다. 다시 선택해주세요.");
				continue;
			}
			scheduler.getNextCall();
		}
		
		scan.close();
	}
}
