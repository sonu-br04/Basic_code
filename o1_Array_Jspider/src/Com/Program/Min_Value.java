package Com.Program;

public class Min_Value {
	public static void main(String[] args) {

		int[] a = { 5, 3, 8, 4, 1, 4 };

		int min = a[0];

		for (int n : a) {
			if (n < min) {
				min = n;
			}
		}
		System.out.println(min);
	}
}
