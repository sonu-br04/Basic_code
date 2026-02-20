package Com.Sorting;

import java.util.Arrays;

public class Selection_Sort {
	public static void main(String[] args) {
		int[] a = { 5, 6, 4, 3, 8, 9, 0, 1 };
		sort(a);
		System.out.println(Arrays.toString(a));
	}

	public static void sort(int[] a) {
		for (int i = 0; i < a.length; i++) {
			int midIndex = i;
			for (int j = i + 1; j < a.length; j++) {
				if (a[j] < a[midIndex])
					midIndex = j;

			}
			int temp = a[i];
			a[i] = a[midIndex];
			a[midIndex] = temp;
		}
	}
}
