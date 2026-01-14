package Chapter12.Clone;

class Book implements Cloneable{
	
	String title;

	public Book(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public String toString() { // toString 데이터 출력
		return "Book [title=" + title + "]";
		//return title;
	}
	
	
	
} // Book

public class MyBook_03 {

	public static void main(String[] args) throws CloneNotSupportedException { //

		Book book1 = new Book("자바");
		System.out.println(book1); 
		Book book2 = (Book)book1.clone();
		System.out.println(book2);
		
		book2.setTitle("오라클");
		System.out.println(book2);
		
		book2.equals(book2); // equals String만 사용가능 int 사용하려면 재정의
	}

}
