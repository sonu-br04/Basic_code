package Com.Constructor;

class A {
	A() {
		System.out.println("Executing Constructor");
	}
}

public class Test1 {
	public static void main(String[] args) {

		new A();

		System.out.println("----------------------");
		new A();

	}
}
