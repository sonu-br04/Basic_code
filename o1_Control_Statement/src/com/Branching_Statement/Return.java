package com.Branching_Statement;

public class Return {
	public static void main(String[] args) {
		System.out.println("main starts");
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
			if (i % 3 == 0)
				return;
		}
		System.out.println("Main Ends");
	}
}
