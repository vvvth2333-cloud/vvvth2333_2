package Chapter12.Clone;

public class Point {

	int x;
	int y;
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public String toString() { //주소를 데이터로 변환해서 출력 // point만 toString하면 radius만 출력
		return "Point [x=" + x + ", y=" + y + "]";
	}
	
	
}
