package com.project;

public class ConditionalStatement {

	public static void main(String[] args) {
		int a=8;
		int b=4;
		/*if(a>b) {
			System.out.println("a is greater");
		}*/
		int age=15;
		if(age>=18) {
			System.out.println("eligible for voting");
		}
		else {
			System.out.println("not eligible for voting");
		}
//		if u divide a number by number 2 , if remainder comes zero, then it is even 
		int num= 9;
		if(num%2==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
	}

}
