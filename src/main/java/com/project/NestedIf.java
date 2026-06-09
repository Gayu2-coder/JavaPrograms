package com.project;

public class NestedIf {

	public static void main(String[] args) {
/*		int num= 9;
		if(num%2==0) {
			System.out.println("odd");
		}
		if(num%2==1) {
			System.out.println("odd");
		}*/
//		nested if
//		if-true block, else-false block
		int mark=90;
		if(mark>=35)
		{
		if(mark>=80)
				{
			System.out.println("leader");
			}
			
		}
		else {
			System.out.println("not leader");
		}
		System.out.println("bye");
	}

}
