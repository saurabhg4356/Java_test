package Q1;

class Emp{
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
	
	
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp(1, "saurabh", 2000);
		System.out.println(emp);
	}

}
