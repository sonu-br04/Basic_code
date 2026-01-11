package com.Demo;

public class Demo {
	public static void main(String[] args) {

		byte a = 10; // 1 byte
		int b = a; // 4 byte (Widening)
		System.out.println(a + " " + b); // 10 10

		int c = 20; // 4 byte
		byte d = (byte) c; // 1 byte (Narrowing)

		System.out.println(c + " " + d); // 20 20
	}
}
