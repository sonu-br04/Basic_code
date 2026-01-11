package com.Method;
// Method with return type and without parameter

public class Example3 {

	int getNumber() {// method return type no parameter
		return 10; // return type integer
	}

	public static void main(String[] args) {
		Example3 obj = new Example3();
		int result = obj.getNumber(); // calling the method
		System.out.println(result);
	}
}
