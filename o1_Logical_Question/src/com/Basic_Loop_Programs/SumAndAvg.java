package com.Basic_Loop_Programs;

public class SumAndAvg {

	public static void main(String[] args) {

		int[] a = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		int sum = 0;

		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}

		double avg = sum / 10.0;

		System.out.println("Sum = " + sum);
		System.out.println("Average = " + avg);
	}
}
