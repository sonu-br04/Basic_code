package com.Variable;

public class Student {

	String name; // instance variable
	String email; // instance variable
	static String institute; // static variable

	public static void main(String[] args) {
		Student.institute = "ashokit"; // initializing static variable

		Student ankit = new Student();// creation object
		ankit.name = "Ankit"; // initializing instance variable

		Student gautam = new Student(); // creation object
		gautam.name = "Gautam"; // initializing instance variable

		System.out.println("Name: " + ankit.name);
		System.out.println("Institute: " + Student.institute);

		System.out.println("Name: " + gautam.name);
		System.out.println("Institute: " + Student.institute);
	}
}
