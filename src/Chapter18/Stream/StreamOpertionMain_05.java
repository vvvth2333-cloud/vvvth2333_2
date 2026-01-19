package Chapter18.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamOpertionMain_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student[] stuArr = { new Student(1, "홍길동", 85), new Student(2, "이범석", 77), new Student(3, "김홍석", 84),
				new Student(4, "최민호", 56), new Student(5, "김수정", 66), new Student(6, "최혜진", 79) };
	
		// 학생 이름만 추출 후 리스트에 저장
        List<String> list = Arrays.stream(stuArr)
                                  .map(Student::getName)
                                  .collect(Collectors.toList());

        // 출력
        list.forEach(System.out::println);
        
        System.out.println("---------------------------");
        System.out.println();
        //영어 점수만 가져오기
        List<Integer> scoreList = Arrays.stream(stuArr)
                .map(Student::getEng)
                .collect(Collectors.toList());
       scoreList.forEach(System.out::println);

        System.out.println("---------------------------");
        System.out.println();
        //영어 점수가 70점 이상인 학생 이름만 가져오기
       List<String> highScoreNames =
    	        Arrays.stream(stuArr)
    	              .filter(s -> s.getEng() >= 70)
    	              .map(Student::getName)
    	              .collect(Collectors.toList());

    	highScoreNames.forEach(System.out::println);
    }
}