package Chapter14.treeset;

import java.util.Comparator;

public class AgeComparator {

	public class AgeCpmarator implements Comparator<Employee> {

		@Override
		public int compare(Employee e1, Employee e2) {
			// TODO Auto-generated method stub
			return Integer.compare(e1.age(), e2.age());
		}
		
		
	}
}
