package com.Blr;

public class PrimeNumber {
	
	    // Recursive method to check prime
	    static boolean isPrime(int num, int i) {
	        if (num <= 1) return false;          // 0 and 1 are not prime
	        if (i == 1) return true;             // reached 1 → prime
	        if (num % i == 0 ) return false;      // divisible → not prime
	        return isPrime(num, i - 1);          // check next smaller divisor
	    }

	    public static void main(String[] args) {
	        int num = 4; // change number here
	        if (isPrime(num, num / 2))
	            System.out.println(num + " is a prime number.");
	        else
	            System.out.println(num + " is not a prime number.");
	    }
	}


