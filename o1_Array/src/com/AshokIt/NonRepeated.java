package com.AshokIt;

public class NonRepeated {
	public static void main(String[] args) {

		int arr[] = { 2, 9, 3, 2, 3 , 1, 4, 5, 6 };

		for (int i = 1; i < arr.length; i++) {
			int count = 0;

			for (int j = 0; j < arr.length; j++) {

				if (arr[i] == arr[j]) {
					count++;

				}
			}

			if (count == 1) {
				System.out.println(arr[i] + " ");
			}
		}

	}
}
