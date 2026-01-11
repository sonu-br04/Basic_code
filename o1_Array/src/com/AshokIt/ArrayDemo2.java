package com.AshokIt;

import java.util.Arrays;

public class ArrayDemo2 {
	public static void main(String[] args) {

		int arr[] = { 15, 8, 9, 2, 11, 4 };

		System.out.println("Array Before Sorting :: ");

		for (int i = 0; i < arr.length; i++) {
	 		System.out.println(arr[i] + " ");
		}
		Arrays.sort(arr);
		System.out.println("Array After Sorting :: ");

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i] + " ");
	}
}
}
