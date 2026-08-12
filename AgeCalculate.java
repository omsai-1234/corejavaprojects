package project1;
import java.util.Scanner;
public class AgeCalculate {
	public static void main(String[]arg) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter our Birth Year=");
		int byear=sc.nextInt();
		System.out.println("Enter our Running Year=");
		int ryear=sc.nextInt();
		double age=ryear-byear;
		System.out.println("Your age="+age);
		
	}

}
