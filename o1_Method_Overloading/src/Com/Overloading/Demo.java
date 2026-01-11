package Com.Overloading;

public class Demo {
	public static void main(String[] args) {

		m1(5.5);
		m1(10, 15.5);
		m1(5, 10, 15);
		m1(20, 30);
	}

	public static void m1(double d) {
		System.out.println("m1(double): " + d);
	}

	public static void m1(int i, double d) {
		System.out.println("m1 (int i , double d) " + i + " , " + d);

	}

	public static void m1(int i, int j, int k) {
		System.out.println("m1 (int i , int j , int k )" + i + " , " + j + " , " + k);

	}

	public static void m1(int i, int j) {
		System.out.println("m1 (int i , int j )" + i + " , " + j);
	}
}
