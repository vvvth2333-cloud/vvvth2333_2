package Chapter18.Stream;

import java.util.Arrays;
import java.util.List;

public class StreamMain_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList
				("윤성환", "김동주", "박현준", "이태양", "강정호");
	
		//길이가 3이상인 이름을 대문자로 바꾸고 정렬하여 출력
		names.stream().filter(name -> name.length()>=3)
		.map(String::toUpperCase).sorted().forEach(System.out::println);
	}

}
