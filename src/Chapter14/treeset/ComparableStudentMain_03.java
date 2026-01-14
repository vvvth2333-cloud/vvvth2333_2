package Chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableStudentMain_03 {

	public static void main(String[] args) {
		
		//students
		List<Student> Students = new ArrayList<Student>();
		
		Students.add(new Student("Alice",85));
		Students.add(new Student("Bob",85));
		Students.add(new Student("Charlie",80));
		
		//comparable
		Collections.sort(Students);
		
		System.out.println("학생들의 점수를 기준으로 오름차순 정렬");
		for (Student student : Students) {
			System.out.println(student);
			
		}

	}

}
