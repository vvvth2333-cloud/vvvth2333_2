package Hashset;

import java.util.HashSet;
import java.util.Set;

public class HashSetMain_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Set<String> hashSet = new HashSet<String>();
		
		//요소추가
		hashSet.add("Apple");
		hashSet.add("Banana");
		hashSet.add("Orange");
		
		hashSet.add("Apple");
		
		System.out.println("HashSet: "+hashSet);
		
		if(hashSet.contains("Banana")); {
			System.out.println("Banana is in the HashSet");
		}
		hashSet.remove("Orange");
		System.out.println("HashSet: "+hashSet);
	}

}
