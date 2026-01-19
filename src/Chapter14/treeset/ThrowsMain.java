package Chapter14.treeset;

import java.util.Scanner;

public class ThrowsMain {

		// 문자열을 숫자로 바꾸어서 구구단 출력
        public void gugudan(String str) {
        	int num = Integer.parseInt(str);
        	for (int i=2; i<10;i++) {
        		System.out.printf("%d*%d = %d\n", num, i, num*i );
        	}
        }
		public void getNumber(String str) throws Exception {
			String s = str.substring(0,1);
			gugudan(s);
		}
		public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ThrowMain_04 te= new ThrowsMain_04();
        
        System.out.println("구구단 숫자 입력 >");
        String s = scanner.next();
        
        te.gugudan(s);
        
        try {
        	te.getNumber(s);
        }catch(Exception e) {
        	
        }
		}
}
