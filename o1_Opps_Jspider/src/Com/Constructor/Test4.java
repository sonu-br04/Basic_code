package Com.Constructor;

class Student {

	String name;
	int rollnum;
	static int num = 1;

	Student(String n) {
		name = n;
		rollnum = num;
		num++;

	}

	void display() {
		System.out.println("Name = " + name);
		System.out.println("RoleNum = " + rollnum);
		System.out.println("*********************");
	}
}

public class Test4 {

	public static void main(String[] args) {

		Student s1 = new Student("Raja");
		Student s2 = new Student("Rani");
		Student s3 = new Student("Satweek");
		
		s1.display();
		s2.display();
		s3.display();

	}

}
