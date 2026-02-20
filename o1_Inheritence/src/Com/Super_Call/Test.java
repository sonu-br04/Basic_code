package Com.Super_Call;

class A {
	A(int i) {
		System.out.println("A(int i ) : " + i);
	}
}

class B extends A {
	B(int i, int j) {
		super(10);
		System.out.println("B(int i , int j )" + i + " , " + j);
	}
}

class C extends B {

	C() {
		super(20, 30);
		System.out.println("C() -cons ");
	}
}

public class Test {
	public static void main(String[] args) {
		new C();
	}

}
