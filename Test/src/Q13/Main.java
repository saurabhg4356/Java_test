package Q13;

class Vehicle{
	void Detail(String name, String description) {
		System.out.println("Vehicle name "+name);
		System.out.println("Vehicle Desc "+description);
	}
}
class Car extends Vehicle{
	@Override
	void Detail(String name, String description) {
		// TODO Auto-generated method stub
		System.out.println("Car Name "+name);
		System.out.println("Car DEsc"+description);
	}
}
class Bike extends Vehicle{
	@Override
	void Detail(String name, String description) {
		// TODO Auto-generated method stub
		System.out.println("Bike Name"+name);
		System.out.println("Bike Desc"+description);
	}
}

public class Main {
	public static void main(String[] args) {
		Car car = new Car();
		car.Detail("BMW", "M5");
		
		Bike bike = new Bike();
		bike.Detail("R15", "Racer Bike");
	}

}
