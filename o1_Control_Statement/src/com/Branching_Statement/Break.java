package com.Branching_Statement;

public class Break {
	public static void main(String[] args) {
		int i;
		for (i = 1; i <= 10; i++) {
			// if (i % 3 == 0)
			// break; // output = 1 and 2
			System.out.println(i);
			if (i % 3 == 0)
				break;// output = 1 to 3
		}
		System.out.println("==");
		System.out.println(i);
	}
}
