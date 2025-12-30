package com.Variable;

import java.util.Scanner;

public class TwoStringInput {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in); // Object creation

		System.out.println("Enter Frist Name");
		String fname = sc.next(); // reading frist name

		System.out.println("Enter Second Number");
		String lname = sc.next(); // raeding second name

		String fullname = (fname + lname);

		System.out.println(fullname); // Print Result

		sc.close();

	}
}
