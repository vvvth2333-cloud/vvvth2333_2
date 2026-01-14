package Chapter12.Hashcode;

public class Key {

	public int number;
	public String name;
	public int addr;
	
	public Key(int number) {
		this.number = number;
	}
	public Key(String name) {
		this.name = name;
	}
	@Override
	public int hashCode() {
		return number;
	}
	@Override
	public boolean equals(Object obj) {
		//obj=부모
		if(obj instanceof Key) {
			Key compareKey=(Key)obj;
			if(this.number == compareKey.number) {
				return true;
			}else{
				return false;
		}
		}
		return false;
	}
}
