package project1;
import java.util.Scanner;
public class FindPer {
	public static void main(String[]arg) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks of sub1");
		double sub1=sc.nextDouble();
		System.out.println("Enter marks of sub2");
		double sub2=sc.nextDouble();
		System.out.println("Enter marks of sub3");
		double sub3=sc.nextDouble();
		System.out.println("Enter marks of sub4");
		double sub4=sc.nextDouble();
		double total=sub1+sub2+sub3+sub4;
		double per=total/4;
		System.out.println("Percentage of student="+per);
	}

}
