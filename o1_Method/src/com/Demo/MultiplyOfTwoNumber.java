package com.Demo;

public class MultiplyOfTwoNumber {

	public static int Multiply(int a, int b) {
		int Multiply = a * b;
		return Multiply;
	}

	public static void main(String[] args) {
		
		int a = 10;
		int b = 2;

		int Multiply = Multiply(a, b);
		System.out.println(" Multiply = " + Multiply);
	}
}
