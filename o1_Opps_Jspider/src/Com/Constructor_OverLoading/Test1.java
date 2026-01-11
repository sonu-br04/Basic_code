package Com.Constructor_OverLoading;

class A {

	A() {
		System.out.println("0 agr ctt");
	}

	A(int i) {
		System.out.println("int arg ctt");
	}
}

public class Test1 {
	public static void main(String[] args) {

		new A();
		new A(10);
	}
}
