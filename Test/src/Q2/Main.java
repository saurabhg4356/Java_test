package Q2;

abstract class Emplyoee{
	abstract void empName(String name);
	abstract void calSal(double sal);
	
}
class Emp1 extends Emplyoee{

	@Override
	void empName(String name) {
		System.out.println("Emp 1 name :"+name);
		
	}

	@Override
	void calSal(double sal) {
		System.out.println("Emp 1 Sal :"+sal);
		// TODO Auto-generated method stub
		
	}
	
}
class Emp2 extends Emplyoee{
	@Override
	void empName(String name) {
		System.out.println("Emp 2 name :"+name);
		
	}

	@Override
	void calSal(double sal) {
		System.out.println("Emp 2 Sal :"+sal);
		// TODO Auto-generated method stub
		
	}
}
class Emp3 extends Emplyoee{
	@Override
	void empName(String name) {
		System.out.println("Emp 3 name :"+name);
		
	}

	@Override
	void calSal(double sal) {
		System.out.println("Emp 3 Sal :"+sal);
		// TODO Auto-generated method stub
		
	}
}	

public class Main {
	public static void main(String[] args) {
		Emp1 emp1 = new Emp1();
		emp1.empName("saurabh");
		emp1.calSal(20000);
		
		Emp2 emp2 = new Emp2();
		emp2.empName("Sahil");
		emp2.calSal(30000);
		
		Emp3 emp3 = new Emp3();
		emp3.empName("Shoeb");
		emp3.calSal(40000);
	}

}
