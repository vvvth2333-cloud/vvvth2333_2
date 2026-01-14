package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class MessageMain_02 {

	public static void main(String[] args) {
		
		Queue<Message> messageQueue = new LinkedList<Message>();
		
		Message lee = new Message("sendMail", "이호준");
	    messageQueue.offer(lee);
		messageQueue.offer(new Message("sendSNS", "김재호"));
		messageQueue.offer(new Message("sendKaKaotalk", "박종윤"));
		
		while(!messageQueue.isEmpty()) {
			Message message=messageQueue.poll();
			
			switch (message.command) {
			case "sendMail": {
		     System.out.println(message.to +"님에게 메일을 보냈습니다.");
		     break;
			}
			case "sendSNS": {
				System.out.println(message.to +"님에게 SNS를 보냈습니다.");
			     break;
			}
			case "sendKaKaotalk": {
				System.out.println(message.to +"님에게 카톡을 보냈습니다.");
			     break;
			}
			}
		}

	}

}
