package com.Jspider;

public class Count {

    public static void main(String[] args) {
        int n = 5674;
        int result = countDigits(n);
        System.out.println("count = " + result);
    }

    public static int countDigits(int n) {
        if (n == 0)   // base condition
            return 0;

        return 1 + countDigits(n / 10); // recursive call
    }
}
