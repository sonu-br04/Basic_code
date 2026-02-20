package Com.Singal_Level;

class A {
	int i = 10;
}

class B extends A {
	int j = 20;
}

public class Test {
	public static void main(String[] args) {

		A a = new A();
		System.out.println(a.i); // 10
		// System.out.println(a.j); // CTE

		B b = new B();
		System.out.println(b.i); // 10
		System.out.println(b.j); // 20
	}
}
