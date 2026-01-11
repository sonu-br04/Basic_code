package Com.Basic;

class A {

	static int i;

	static void m1() {
		System.out.println("Static method");
	}

	void m2() {
		System.out.println(i);
	}
}

public class Test {
	public static void main(String[] args) {

		A.m1(); // static method call

		// A a1 = new A(); // object creation
		A a2 = new A(); // another object

		A.i = 100; // static variable (shared)

		a2.m2(); // prints 100
	}
}
