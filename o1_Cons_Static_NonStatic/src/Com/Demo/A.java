package Com.Demo;

public class A {
	static int i;
	int j;
	static {
		i = 10;

	}
	{
		i = 20;
		j = 30;

	}

	public static void main(String[] args) {
		System.out.println(i); // 40
		A a = new A();
		System.out.println(a.i + "\t" + a.j); // 50 60
	}

	static {
		i = 40;

	}
	{
		i = 50;
		j = 60;
	}
}
