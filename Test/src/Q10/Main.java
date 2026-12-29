package Q10;

class Emp implements Cloneable{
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
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	
}

public class Main {
	public static void main(String[] args) throws CloneNotSupportedException {
		Emp emp = new Emp(1, "Saurabh", 2000);
		System.out.println(emp);
		Emp emp2 = (Emp) emp.clone();
	}

}
