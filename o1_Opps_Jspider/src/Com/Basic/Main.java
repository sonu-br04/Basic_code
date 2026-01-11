package Com.Basic;

class Student {
	int id;
	String name;

	void Display() {
		System.out.println(id + "  " + name);
	}
}

public class Main {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.id = 101;
		s1.name = "Ankit";

		s1.Display();
	}
}
