package Q17;

class Emp{
	int id = 1;
	static String name = "Saurabh";
	void display(String detail) {
		System.out.println(detail);
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		System.out.println(emp.id);
		System.out.println(Emp.name);
		emp.display("BSC It");
	}

}
