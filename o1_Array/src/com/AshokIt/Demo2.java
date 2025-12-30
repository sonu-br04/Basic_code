package com.AshokIt;

public class Demo2 {

	public static void main(String[] args) {

		int arr[] = { 101, 102, 103, 104, 105 };

		arr[0] = 200;

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		//System.out.println(arr[101]); out of bounds for length.
	}
}
