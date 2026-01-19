package Chapter18.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperationMain_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("윤성환", "김동주", "박현준", "이태양", "강정호");
		
		Stream<String> stream=list.stream();
		
		//중간연산 sorted() 수행 후 최종연산 forEach()
		stream.sorted().forEach(System.out::println);
	
	// 에러: 한번 사용한 스트림은 재사용이 안됨
	//중간연산 sorted() 수행 후 최종연산 forEach()
	//stream.filter(s ->s.contains("m")).forEach(System.out::println);
		System.out.println();
		System.out.println("강 or 성이 들어간 이름 출력");
		list.stream().filter(s->s.toUpperCase().contains("강")).forEach(System.out::println);
	   
		System.out.println();
	    System.out.println("이름 길이가 5자 이상인 이름 출력");
	    list.stream().filter(lists -> lists.length() >=5).forEach(System.out::println);
	    System.out.println();
	    
//---------------------------------------------------------------------------------------
	            int arr[] = { 39, 58, 88, 56, 77, 99, 23 };

	            // 오름차순 정렬 후 출력
	            System.out.println("오름차순 정렬 후 출력");
	            Arrays.stream(arr)
	                  .sorted()
	                  .forEach(n -> System.out.print(n + " "));
	            System.out.println();

	            // 짝수 출력 filter()
	            System.out.println("짝수 출력");
	            Arrays.stream(arr)
	                  .filter(n -> n % 2 == 0)
	                  .forEach(n -> System.out.print(n + " "));
	            System.out.println();

	            // 2의 배수도 아니고, 3의 배수도 아닌 숫자 출력
	            System.out.println();
	            System.out.println("2의 배수도 아니고, 3의 배수도 아닌 숫자 출력");
	            Arrays.stream(arr)
	                  .filter(n -> n % 2 != 0 && n % 3 != 0)
	                  .forEach(n -> System.out.print(n + " "));
	        }
	    

	}
	

