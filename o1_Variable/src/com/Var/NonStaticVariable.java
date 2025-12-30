package com.Var;

public class NonStaticVariable {

	int j = 20; // Non Static Variavle
	int i = 10; // Non Static variable 

	public static void main(String[] args) {

		NonStaticVariable n = new NonStaticVariable();
		System.out.println(n.j);
		System.out.println(n.i);

	}
}
