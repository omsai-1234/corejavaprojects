package project1;

import java.util.Scanner;

public class FindEmi {
	public static void main(String[]arg) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the your loan amount");
		double loan=sc.nextDouble();
		System.out.println("Enter how much month you require=");
		double duration=sc.nextDouble();
		double emi=loan/duration;
	   System.out.println("Your monthlay Emi="+emi);
		//int a=10;
		//int c=a++ + ++a;
		//System.out.println(a++ + ++a);22
		//System.out.println(++a + ++a);
		
		
//		
	}

}
