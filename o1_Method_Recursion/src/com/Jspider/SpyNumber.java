package com.Jspider;

public class SpyNumber {
	public static void main(String[] args) {

		System.out.println(isSpy(123, 0, 1));
	}

public static boolean isSpy(int n , int sum , int prod) {
	
if(n<=0)return sum == prod;
return isSpy(n/10 , sum+(n%10) , prod*(n%10));
}
}
