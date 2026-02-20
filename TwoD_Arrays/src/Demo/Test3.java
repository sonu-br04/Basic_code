package Demo;

import java.util.Arrays;

public class Test3 {
	public static void main(String[] args) {
		int[][] a = { { 1, 2 }, { 2, 1 } };
		int[][] b = { { 1, 3 }, { 4, 2 } };
		int[][] c = new int[2][2];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				c[i][j] = a[i][j] + b[i][j];
			}
		}
		System.out.println(Arrays.deepToString(c));
	}
}
