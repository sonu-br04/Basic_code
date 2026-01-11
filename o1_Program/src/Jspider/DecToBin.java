package Jspider;

import java.util.Scanner;

public class DecToBin {

	public static void main(String[] args) {
		System.out.println("Enter Bin");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();

		int bin = 0;
		int i = 1;

		while (n > 0) {
			int b = n % 2; // get remainder
			bin = bin + (b * i); // add remainder at correct place
			i = i * 10; // move to next place (decimal digit)
			n = n / 2; // divide n by 2
		}

		System.out.println(bin);
	}
}
