package Chapter14.stack;
import java.util.Stack;

public class StackTest_01 { //후입선출

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Object obj;
		
		Stack<Object> st = new Stack<>();
		
		if(st.empty()) {
			for(int i=0;i<3;i++) {
				st.push(new String("Hi"+i));
				System.out.println("입력"+i+"번째: "+st.peek());
				//peek는 체크역할
			}
		}//if
		
		
		//하나 출력
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		System.out.println("현재 Top의 위치(peek): "+st.pop());
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		System.out.println("현재 Top의 위치(peek): " +st.peek());
		System.out.println();
		st.push(new String("everybody"));
		System.out.println("현재 Top의 위치(peek): " +st.peek());
		System.out.println();
		st.push(new String("Happy Day"));		
	System.out.println("현재 Top의 위치(peek): " +st.peek());
	}

}
