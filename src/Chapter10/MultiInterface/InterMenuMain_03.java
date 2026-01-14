package Chapter10.MultiInterface;

public class InterMenuMain_03 implements Inter_Menu3{

	public static void main(String[] args) {
		InterMenuMain_03 im = new InterMenuMain_03();

		Inter_Menu1 im1=im; //업캐스팅
		Inter_Menu1 im2=im; //업캐스팅
		Inter_Menu1 im3=im; //업캐스팅
		System.out.println("---Inter_Menu---");
		System.out.println(im1.jajang());
		System.out.println(im1.jjambbong());
		im1.show();
		
		System.out.println("---Inter_Menu2---");
		System.out.println(((InterMenuMain_03) im2).tangsuyuck());
		im2.show();
		
		System.out.println("---Inter_Menu2---");
		System.out.println(((InterMenuMain_03) im3).boggembab());
		im3.show();
	}

	@Override
	public String tangsuyuck() {
		// TODO Auto-generated method stub
		return "c급 탕수육";
	}

	@Override
	public String boggembab() {
		// TODO Auto-generated method stub
		return "볶음밥이다";
	}

	@Override
	public String jajang() {
		// TODO Auto-generated method stub
		return "짜장면이다";
	}

	@Override
	public String jjambbong() {
		// TODO Auto-generated method stub
		return "해삼내장 짬뽕";
	}

}
