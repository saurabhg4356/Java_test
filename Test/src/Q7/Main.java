package Q7;
class Emp {
	private int id;
	private String name;
	private String pass;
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
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", pass=" + pass + "]";
	}
	
	
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("saurabh");
		emp.setPass("saurabh");
		
		Implementer implementer = new Implementer();
		implementer.update(3, "admin02");
		implementer.show();
	}
}
