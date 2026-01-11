package com.Jspider;

public class D {
	public static void main(String[] args) {

		System.out.println(add(10, 20));
		System.out.println(pow(5, 3));
	}

	public static int add(int a, int b) {
		return a+b;

	}
	public static int pow(int b , int p) {
		int res = 1;
		for(int i=1; i<=p ; i++) {
			res*=b;
		}
		return res;
	}
}

