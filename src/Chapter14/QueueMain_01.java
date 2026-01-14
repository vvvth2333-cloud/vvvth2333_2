package Chapter14;

import Hashset.SolDeskMember;

public class QueueMain_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyQueue queue = new MyQueue();

		queue.enQueue("A");
		queue.enQueue("B");
		queue.enQueue("C");

		System.out.println(queue);

		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());

		System.out.println(queue);
		
	}

}
