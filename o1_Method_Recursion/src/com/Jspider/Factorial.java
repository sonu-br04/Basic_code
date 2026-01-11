package com.Jspider;

public class Factorial {

	    public static void main(String[] args) {
	        int n = 5;
	        int result = fact(n);
	        System.out.println("Factorial = " + result);
	    }

	    public static int fact(int n) {
	        if (n == 0)   // base condition
	            return 1;

	        return n * fact(n - 1); // recursive call
	    }
	}


