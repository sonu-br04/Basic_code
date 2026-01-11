package Com.Method2;

public class A {
	static int i;
	int j;

	public static void main(String[] args) {

		A.i = 20; // assigning value to static variable i

		A a1 = new A();
		A a2 = new A();

		a2.j = 10;
		System.out.println(a2.j);
		System.out.println(A.i);
	}
}
