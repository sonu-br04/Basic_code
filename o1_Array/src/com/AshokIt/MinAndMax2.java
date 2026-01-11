package com.AshokIt;

public class MinAndMax2 {
	public static void main(String[] args) {

		int arr[] = { 15, 8, 9, 2, 11, 4 };

		int min = arr[0];

		int max = arr[0];

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] > max) {
				max = arr[i];

			}
			if (arr[i] < min) {
				min = arr[i];

			}
		}
		System.out.println("Min Element :: " + min);
		System.out.println("Max Element :: " + max);

	}
}
