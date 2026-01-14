package Chapter14.arraylist;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayList_03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> list = new ArrayList<String>();
		
		list.add("윤성환");
		list.add("오재원");
		list.add("김동주");
		list.add("정수근");
		list.add("유창식");
		list.add("임태훈");
		
		System.out.println("아이들팀 전체: "+list);
		System.out.println("-----------------");
		
		//반복자(Iterator)
		Iterator<String> it=list.iterator();
		
		while(it.hasNext()) {
			String v=it.next(); //다음에 읽을거 알아서 가져옴, unboxing
			System.out.println(v + " ");
	}
	}
}
