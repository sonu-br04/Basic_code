package com.App;

import java.util.Scanner;

public class GuessNumber {
	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter Your Namne ");
		String name = s.next();
		int score = 0;

		int r = (int) (Math.random() * 9) + 1;

		for (int i = 1; i <= 3; i++) {

			System.out.println("Guess a number Between (1-9)");
			int n = s.nextInt();
			if (r == n) {

				score += 10;
				r = (int) (Math.random() * 9) + 1;
			}
		}
		System.out.println(name + " your score is :" + score);
	}
}
