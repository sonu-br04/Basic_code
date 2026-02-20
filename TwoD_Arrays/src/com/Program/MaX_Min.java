package com.Program;

public class MaX_Min {
	public static void main(String[] args) {
		int[][] a = { { 1, 2 }, { 3, 4 } };
		int max = 0;
		int min = a[0][0];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if (a[i][j] > max)
					max = a[i][j];
				if (a[i][j] < min)
					min = a[i][j];
			}
		}
		System.out.println(max);
		System.out.println(min);
	}
}
