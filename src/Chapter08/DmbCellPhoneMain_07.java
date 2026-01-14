package Chapter08;

public class DmbCellPhoneMain_07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//11 Java폰 블랙
        DmbCellphone dmb = new DmbCellphone(11, "Java폰", "검정");
        
        //상속받은 필드
        System.out.println("모델: "+dmb.model);
        System.out.println("색상: "+dmb.color);
        
        //자식클래스 필드
        System.out.println("채널: "+dmb.channel);
        
      //전화통화 구현
        dmb.powerOn();
        dmb.bell();
        dmb.sendVoice("여보세요");
        dmb.receiveVoice("안녕하세요! 저는 홍길동입니다.");
        dmb.sendVoice("네, 반갑습니다.");
        dmb.hangUp();

       
	}

}
