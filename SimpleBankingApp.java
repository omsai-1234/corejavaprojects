package project1;

import java.util.Scanner;
public class SimpleBankingApp {
	public static void main(String[]arg) {
		Scanner sc=new Scanner(System.in);
		System.out.println("For transaction enter yor Pin=");
		String pin=sc.next();
		if(pin.equals("onkar1234")) {
			System.out.println("Welcome to SBI Bank😊");
			System.out.println("Enter the Option=");
			System.out.println("1:Chake Balance");
			System.out.println("2:Deposit Amount");
			System.out.println("3:Withdraw Amount");
			System.out.println("4:Exit....");
			int option=sc.nextInt();
			double balance=100000;
			if(option==1) {
				System.out.println("Your balance is="+balance);
			}else if(option==2) {
				System.out.println("Enter deposit amount=");
				double diposit=sc.nextDouble();
				if(diposit>0) {
					balance+=diposit;
					System.out.println("You successfuly deposit👍\nBalance="+balance);
				}else {
					System.out.println("Please Deposit  amount more than 0");
				}
			}else if(option==3){
				System.out.println("Enter withdraw amount=");
				double withdraw=sc.nextDouble();
				if(withdraw<=balance) {
					balance-=withdraw;
					System.out.println("You successfuly withdraw Thank you👍/nBalance="+balance);
				}else {
					System.out.println("Insufficiant balance🤦‍♂️...");
				}

			}else if(option==4) {
				System.out.println("Exit successfully👍");
			}else {
				System.out.println(" Please Enter valid option");
			}
		}else {
			System.out.println("Please enter correct pin");
		}

	}

}
