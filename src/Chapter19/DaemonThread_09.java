package Chapter19;

public class DaemonThread_09 implements Runnable{

	static boolean autoSave = false;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    DaemonThread_09 dm = new DaemonThread_09();
    Thread t=new Thread(dm);
    t.setDaemon(true);
    t.start();//데몬스레드 실행
	
    for(int i=0;i<5;i++) {
    	//메인스레드
    	try {
    		Thread.sleep(1000);
    	} catch (Exception e) {
    		e.printStackTrace();
    }
    	System.out.println(i); //메인
    	if(i==3) {
    		autoSave=true;
    	}
    }
	}
	
	@Override
	public void run() {
		while(true) {
			try {
				Thread.sleep(3000);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
			if(autoSave) {
				System.out.println("자동 저장 됩니다.");
			}
		}
	}
}

	

