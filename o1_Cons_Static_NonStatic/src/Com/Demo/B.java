package Com.Demo;

public class B {

	static {
		new B();
		System.out.println("Static-Block-1");

	}
	{
		System.out.println("Non-Static-Block-1");

	}

	public static void main(String[] args) {

		System.out.println("Main Starts");
		{
			new B();

		}
		System.out.println("Main ends");
	}

	static {
		System.out.println("Static-Block-2");
	}
	{
		System.out.println("Non-Static-Block-2");
	}
}
