package Com.Program;

public class Odd {
	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		for (int n : a) { // element
			if (n % 2 != 0) {
				System.out.println(n);
			}
		}
		System.out.println("===");
		for (int i = 0; i <= a.length - 1; i++) {

			if (a[i] % 2 != 0) { // index 
				System.out.println(a[i]);

			}

		}
	}
}
