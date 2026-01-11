package Com.Basic;

class B {
	static int i;

	static void m1() {
		// System.out.println(i); // complier time error
	}

	void m2() {
		System.out.println(i); // Perfectly fine
	}
}

public class Test2 {
	public static void main(String[] args) {
		System.out.println("Hello Wold");
	}
}
