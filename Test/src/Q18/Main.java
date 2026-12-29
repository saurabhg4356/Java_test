package Q18;

import java.util.Enumeration;
import java.util.Vector;

class Emp{
	private int id;
	private String name;
	private double sal;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	
	
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("saurabh");
		emp.setSal(20000);
		
		Emp emp2 = new Emp();
		emp2.setId(2);
		emp2.setName("Sahil");
		emp2.setSal(2000);
		
		Emp emp3 = new Emp();
		emp3.setId(3);
		emp3.setName("Shoeb");
		emp3.setSal(30000);
		
		
		Vector<Emp> emps = new Vector<Emp>();
		emps.add(emp);
		emps.add(emp2);
		emps.add(emp3);
		
		Enumeration<Emp> enumeration = emps.elements();
		while (enumeration.hasMoreElements()) {
			Emp emp4 = (Emp) enumeration.nextElement();
			System.out.println(emp4);
			
		}
	}

}
