package Com.Basic;

class C {

	int i;

	void m1() {
		System.out.println(i);
	}
}

public class Test3 {
	public static void main(String[] args) {

		C c1 = new C();
		c1.i = 10;

		C c2 = new C();
		c2.i = 20;

		c1.m1();
		c2.m1();
	}
}
