package Q16;


class Car {
	static int CarId = 1;
	static String carName = "BMW";
	String carDetail = "M5";
	double carSpeed = 100;
	
	static void carId() {
		System.out.println(CarId);
	}
	static void carName() {
		System.out.println(carName);
	}
	void carDetail() {
		System.out.println(carDetail);
	}
	void carSpeed() {
		System.out.println(carSpeed);
	}
}
public class Main {
	public static void main(String[] args) {
		Car car = new Car();
		System.out.println(Car.CarId);
		System.out.println(Car.carName);
		System.out.println(car.carDetail);
		System.out.println(car.carSpeed);
		Car.carId();
		Car.carName();
		car.carSpeed();
		car.carDetail();
		
	}

}
