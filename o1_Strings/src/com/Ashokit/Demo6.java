package com.Ashokit;

import java.util.Arrays;

public class Demo6 {
	public static void main(String[] args) {

		String s1 = "hyderabad";

		System.out.println(s1.indexOf('a'));

		System.out.println(s1.lastIndexOf('a'));

		System.out.println(s1.indexOf('z'));

		System.out.println(s1.substring(0, 5));

		System.out.println(s1.substring(0));

		System.out.println(s1.substring(3));

		String s2 = "hi@hello@howareyou";

		String[] arr = s2.split("@");

		System.out.println(Arrays.toString(arr));

	}
}
