package com.Post_Pre_Increment;

public class PostPre {

	public static void main(String[] args) {

		int a = 5;

		int b = ++a + a++ + a++ + ++a;
		// int b = 6 + 6 + 7 + 9 ==> 28

		System.out.println(b);
	}

}
