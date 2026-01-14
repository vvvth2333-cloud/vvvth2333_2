package Chapter12.Wrapper;

import javax.swing.JOptionPane;

public class WrapperMain_03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// int=integer 같은 등급 

		String str1 = "";
		String str2 = "";
		char ch = 65; //A
		double num1, num2;
		
		num1=Double.parseDouble(JOptionPane.showInputDialog("값1"));
		num2=Double.parseDouble(JOptionPane.showInputDialog("값2"));
		//jopt가 string인데 double은 등급이 안맞아서 dou.parse로 같은 str으로
		//등급 맞춰줌
		
		if(num2 !=0) {
			System.out.println(num1/num2);
		}
		//isDigit: 숫자인지 아닌지
		if(Character.isDigit(ch)) {
			System.out.println(ch +"는 숫자입니다.");
		}else{
			System.out.println(ch +"는 문자입니다.");
	}//if
	}
}
