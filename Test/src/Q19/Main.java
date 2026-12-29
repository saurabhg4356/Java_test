package Q19;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Emp implements Comparable<Emp>{
	int id;
	String name;
	double sal;
	public Emp(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	@Override
	public int compareTo(Emp o) {
		if(this.id < o.id) {
			return -1;
		}
		else if(this.id > o.id) {
			return 1;
		}
		else {
			return 0;
		}
	}
	
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp(1, "Saurabh", 1000);
		Emp emp2 = new Emp(3, "Sahil", 2000);
		Emp emp3 = new Emp(2, "Shoeb", 3000);
		
		List<Emp> emps = new ArrayList<Emp>();
		emps.add(emp);
		emps.add(emp2);
		emps.add(emp3);
		
		Iterator<Emp> iterator = emps.iterator();
		while (iterator.hasNext()) {
			Emp emp4 = (Emp) iterator.next();
			System.out.println(emp4);
		}
		Collections.sort(emps);
		Iterator<Emp> iterator2 = emps.iterator();
		while (iterator2.hasNext()) {
			Emp emp5 = (Emp) iterator2.next();
			System.out.println(emp5);
		}
				
	}

}
