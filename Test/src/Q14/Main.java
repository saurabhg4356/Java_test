package Q14;

interface Company{
	void comDetail();
	void comPolicy();
}
class Ceo implements Company{

	@Override
	public void comDetail() {
		System.out.println("Ceo Detail");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void comPolicy() {
		System.out.println("Ceo Poluicy");
		// TODO Auto-generated method stub
		
	}
	
}
class Manager extends Ceo{
	@Override
	public void comDetail() {
		// TODO Auto-generated method stub
		System.out.println("Manager Detail");
	}
	@Override
	public void comPolicy() {
		// TODO Auto-generated method stub
		System.out.println("Manager Policy");
	}
}
class Emp extends Manager{
	@Override
	public void comDetail() {
		// TODO Auto-generated method stub
		System.out.println("Emp Detail");
	}
	@Override
	public void comPolicy() {
		// TODO Auto-generated method stub
		System.out.println("EMp Policy");
	}
}

public class Main {
	public static void main(String[] args) {
		Ceo ceo = new Ceo();
		ceo.comDetail();
		ceo.comPolicy();
		
		Manager manager = new Manager();
		manager.comDetail();
		manager.comPolicy();
		
		Emp emp = new Emp();
		emp.comDetail();
		emp.comPolicy();
	}

}
