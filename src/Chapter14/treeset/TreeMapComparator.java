package Chapter14.treeset;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapComparator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//comparator 사용: key 내림차순
		TreeMap<Integer, Integer> scoreMap =
				new TreeMap<>(Comparator.reverseOrder());
		
		scoreMap.put(1003, 85);
		scoreMap.put(1003, 85);
		scoreMap.put(1003, 85);
		
		System.out.println("전체출력: " + scoreMap);
		
		//treemap 매서드
		System.out.println("가장 큰 학생 번호" )+scoreMap;
		
	}

}
