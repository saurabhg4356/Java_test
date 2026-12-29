package Q15;

import java.io.IOException;

class A{
	void meth() throws IOException {
		IOException exception = new IOException();
		throw exception;
	}
}

class B extends A{
	void meth2() throws IOException {
		A a = new A();
		a.meth();
	}
}
class C extends B{
	void meth3() {
		B b = new B();
		try {
			b.meth();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
public class Main {
	public static void main(String[] args) {
		C c = new C();
		c.meth3();
	}

}
