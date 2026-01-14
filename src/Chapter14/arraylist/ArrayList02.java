package Chapter14.arraylist;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayList02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> list = new ArrayList<Integer>();
		System.out.println("list.size: "+list.size());
		
		list.add(100);
		list.add(50);
		System.out.println("list.size: "+list.size());
		
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i));
		}
		System.out.println("----------Iterator----------");
		//list.iterator(): 일반 데이터를 반복 구조로 형변환 -> hasNext사용 ()
		Iterator<Integer> it=list.iterator();
		
		while(it.hasNext()) {
			int v=it.next(); //다음에 읽을거 알아서 가져옴, unboxing
			System.out.println(v);
		}
		
	}

}
