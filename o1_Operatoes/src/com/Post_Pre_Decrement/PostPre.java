package com.Post_Pre_Decrement;

public class PostPre {

	public static void main(String[] args) {

		int a = 5;
		
		int b = a-- + --a + a--; // int b = 5 + 3 + 3
		
		System.out.println(b);
	}
}
