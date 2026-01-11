package Com.Method2;

public class Emp {

	String name;
	int id;
	int age;
	static String ComName;

	public static void main(String[] args) {
		Emp e1 = new Emp();
		e1.name = "Thala";
		e1.id = 7;
		e1.age = 43;

		Emp e2 = new Emp();
		e2.name = "King";
		e2.id = 18;
		e2.age = 37;

		e2.ComName = "TeamIndia";

		System.out.println(e1.name + "  " + e1.id + " " + e1.age + " " + e2.ComName);
		System.out.println(e2.name + "  " + e2.id + " " + e2.age + " " + e2.ComName);
	}
}
