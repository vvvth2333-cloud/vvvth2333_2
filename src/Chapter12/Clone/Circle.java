package Chapter12.Clone;

import java.awt.Point;

public class Circle implements Cloneable { 

	Point point;
	int radius;
	
	public Circle(int x, int y, int radius) {
		point = new Point(x, y);
		this.radius = radius;
	}
	
	

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}



	@Override
	public String toString() { //메모리 데이터변환
		return "Circle [point=" + point + ", radius=" + radius + "]";
	}
	
}
