package com.Variable;

public class User {

	int age; // instance variable

	public static void main(String[] args) {

		User raju = new User(); // object creation(1)
		raju.age = 20; // initializing instance variable
		System.out.println(raju.age);

		User rani = new User();// object creation(2)
		rani.age = 25; // initializing instance variable
		System.out.println(rani.age);

		User ashok = new User(); // object creation(3)
		ashok.age = 30;
		System.out.println(ashok.age);
	}
}
