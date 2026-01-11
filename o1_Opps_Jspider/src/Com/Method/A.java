package Com.Method;

public class A {
	int i; // instance variable
	int j; // instance variable

	public void m1() { // instance variable
		System.out.println(i);
		System.out.println(j);

	}

	public static void main(String[] args) {
		A a1 = new A(); // object creation
		a1.i = 10; // assigning value to i
		a1.j = 20; // assigning value to j

		a1.m1(); // method call using a1

		A a2 = new A(); // second object
		a2.m1(); // method call using a2

	}
}
