package Chapter14.arraylist;

import java.util.ArrayList;
import java.util.List;

public class List_01 {

	public static void main(String[] args) {
		
	
	//ArrayList<String> student=new ArrayList<String>();
	List<String> students=new ArrayList<String>();
	
	students.add("Alice");
	students.add("Bob");
	students.add("Charlie");
	students.add("Diana");
	
	System.out.println("------Student List------");
	for(String student:students) {
		System.out.println(student);
	}
    //특정 학생을 제거
	students.remove("Bob");
}
}