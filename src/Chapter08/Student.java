package Chapter08;

public class Student extends People {

	public int studentNo;
	public String phone;
	
	public Student(String name, String ssn, int studentNo) {
		//super();//people()x
		super(name,ssn);
		this.studentNo=studentNo;
	}
}
