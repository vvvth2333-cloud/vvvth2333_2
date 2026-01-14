package Chapter15.Hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class MapDifference_03 {

	public static void main(String[] args) {
		
		Map<String, String> hashMap = new HashMap<>();
		
		hashMap.put("apple", "red");
		hashMap.put("banana", "yellow");
		hashMap.put("grape", "purple");
		hashMap.put("orange", "orange");

		//hashmap 출력 (순서 보장되지 않음)
		System.out.println("---LinkedHashMap 출력(순서보장)---");
		for(Map.Entry<String, String> entry:hashMap.entrySet()) {
			System.out.println(entry.getKey() +":"+ entry.getValue());
		}
		
		Map<String, String> linkedhashMap = new LinkedHashMap<String, String>();
		
		hashMap.put("apple", "red");
		hashMap.put("banana", "yellow");
		hashMap.put("grape", "purple");
		hashMap.put("orange", "orange");
		
		//hashmap 출력 (순서 보장)
		System.out.println("---LinkedHashMap 출력(순서보장)---");
		for(Map.Entry<String, String> entry:linkedhashMap.entrySet()) {
			System.out.println(entry.getKey() +":"+ entry.getValue());
		}
		
	}

}
