package com.Basic;

public class Demo2 {
	public static void main(String[] args) {
		int x = 8;
		boolean ans = automorphic(x);
		if (ans) {
			System.out.println("Automorphic Number::");
		} else {
			System.out.println("Not Automorphic ::");
		}

	}

	public static boolean automorphic(int n) {
		int squre = n * n;
		boolean flag = true;
		while (n > 0) {
			if (n % 10 != squre % 10) {
				flag = false;
				break;
			}
			n /= 10;
			squre /= 10;

		}
		return flag;
	}

}
