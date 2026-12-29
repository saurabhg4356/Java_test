package Q12;

class Outer{
	final int a = 10;
	void meth() {
		class Inner{
			void meth2() {
				System.out.println(a);
			}
		}
		Inner inner = new Inner();
		inner.meth2();
	}
}

public class Main {
	public static void main(String[] args) {
		Outer outer = new Outer();
		outer.meth();
	}

}
