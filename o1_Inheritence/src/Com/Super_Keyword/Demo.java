package Com.Super_Keyword;

class A {
	int i = 10;

}

class B {
	int i = 20;
	int j = 40;

	public void m1() {
		System.out.println(i);
		System.out.println(j);
	}
}

class C extends B {
	int i = 30;

	public void m2() {
		m1();

		System.out.println(i);
		System.out.println(super.j);
		System.out.println(super.i);
	}

}

public class Demo {
	public static void main(String[] args) {
		C c = new C();
		c.m2();

	}
}
