package Com.Basic;

public class Demo2 {
	public static void main(String[] args) {

		int[] a = new int[5];

		a[0] = 10;
		a[1] = 20;
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;

		for (int i = 0; i <= a.length - 1; i++) {
			System.out.println(a[i]);
		}
		System.out.println("==");

		for (int n : a) {
			System.out.println(n);
		}
		System.out.println("===");

		for (int j = a.length-1; j >= 0; j--) {
			System.out.println(a[j]);

		}
	}
}
