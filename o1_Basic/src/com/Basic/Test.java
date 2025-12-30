package com.Basic;
public class Test {
    public static void main(String[] args) {

       int n=10; 
        int count = 0;

        for (int i = 1; i <= n/2; i++) {
            if (n % i == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }
    }
}
