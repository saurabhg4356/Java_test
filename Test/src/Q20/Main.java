package Q20;

class Car{
	private int carid;
	private String carName;
	private String carDetail;
	private double carPrice;
	public int getCarid() {
		return carid;
	}
	public void setCarid(int carid) {
		this.carid = carid;
	}
	public String getCarName() {
		return carName;
	}
	public void setCarName(String carName) {
		this.carName = carName;
	}
	public String getCarDetail() {
		return carDetail;
	}
	public void setCarDetail(String carDetail) {
		this.carDetail = carDetail;
	}
	public double getCarPrice() {
		return carPrice;
	}
	public void setCarPrice(double carPrice) {
		this.carPrice = carPrice;
	}
	@Override
	public String toString() {
		return "Car [carid=" + carid + ", carName=" + carName + ", carDetail=" + carDetail + ", carPrice=" + carPrice
				+ "]";
	}
	
	
}

public class Main {
	public static void main(String[] args) {
		Car car = new Car();
		car.setCarid(1);
		car.setCarName("BMW");
		car.setCarDetail("M5");
		car.setCarPrice(300000);
		
		System.out.println(car.getCarid());
		System.out.println(car.getCarName());
		System.out.println(car.getCarDetail());
		System.out.println(car.getCarPrice());
	}

}
