package com.Jspider;

public class SumOfNaturalNumber {

	    public static void main(String[] args) {
	        int n = 5;
	        int result = sum(n);
	        System.out.println("Sum = " + result);
	    }

	    public static int sum(int n) {
	        if (n == 0)          // base condition
	            return 0;

	        return n + sum(n - 1); // recursive call
	    }
	}


