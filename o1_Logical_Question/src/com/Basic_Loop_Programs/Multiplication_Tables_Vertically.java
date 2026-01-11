package com.Basic_Loop_Programs;

public class Multiplication_Tables_Vertically {

	public static void main(String[] args) {

		int n = 5; // tables from 1 to n

		for (int i = 1; i <= n; i++) { // table number
			System.out.println("Table of " + i);

			for (int j = 1; j <= 10; j++) { // multiplier
				System.out.println(i + " x " + j + " = " + (i * j));
			}

			System.out.println(); // blank line after each table
		}
	}
}
