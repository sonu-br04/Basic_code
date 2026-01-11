package Com.Method;

public class B {
	int i;
	static int j;

	public void m1() {
		i++;
		j++;

	}

	public static void main(String[] args) {

		B b1 = new B();
		B b2 = new B();
		B b3 = new B();

		b1.m1();
		b2.m1();
		b3.m1();

		System.out.println(b1.i + " " + b1.j);
		System.out.println(b2.i + " " + b2.j);
		System.out.println(b3.i + " " + b3.j);

	}
}
