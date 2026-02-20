package Com.Program;

public class SecondMax {

	public static void main(String[] args) {
		int[] a = { 5, 3, 1, 8, 9, 2 };

		int max1 = 0;
		int max2 = 0;

		for (int i = 0; i < a.length; i++) {

			if (a[i] == max1)
				continue;
			if (a[i] > max1) {

				max2 = max1;
				max1 = a[i];
			} else if (a[i] > max2)
				max2 = a[i];
		}
		System.out.println(max1);
		System.out.println(max2);
	}
}
