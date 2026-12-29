package Q9;

public class Car {
	private int carID = 1;
	public String carName = "BMW";
	protected String carDetail = "M5";
	double carPrice = 2000;
	
	public static void main(String[] args) {
		Car car = new Car();
		System.out.println(car.carID);
		System.out.println(car.carName);
		System.out.println(car.carDetail);
		System.out.println(car.carPrice);
	}

}

class Car2 extends Car{
	public static void main(String[] args) {
		
	
	Car2 car2 = new Car2();
	System.out.println(car2.carDetail);
	System.out.println(car2.carName);
	System.out.println(car2.carPrice);
	
	}
}

class Car3 {
	public static void main(String[] args) {
		Car car = new Car();
		System.out.println(car.carName);
		System.out.println(car.carDetail);
		System.out.println(car.carPrice);
	}
}

