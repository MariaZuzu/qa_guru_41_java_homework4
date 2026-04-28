package com.zuuma10;

public class Main {
    public static void main(String[] args) {

        int a = 15;
        int b = 3;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);

        int c = 6;
        double d = 8.0;
        double result = (c * d + 2)/2;
        System.out.println(result);

        int e = 4;
        int f = 2;
        System.out.println(e > f);
        System.out.println(e < f);
        System.out.println(e >= f);
        System.out.println(e <= f);

        int max = Integer.MAX_VALUE;
        System.out.println(max);
        System.out.println(max + 1);
    }
}