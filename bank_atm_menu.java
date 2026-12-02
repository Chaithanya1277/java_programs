package project3;

import java.util.Scanner;

public class bank_atm_menu {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double balance=3000;
		int choice;
		do {
			System.out.println("1.Check Balance");
			System.out.println("2.Deposit");
			System.out.println("3.withdraw");
			System.out.println("4.Exit");
			choice=sc.nextInt();
			switch(choice){
			case 1:
				System.out.println(balance);
				break;
			case 2:
				double deposit=sc.nextDouble();
				if(deposit>0) {
				System.out.println("deposit successfully");
				balance=balance+deposit;
				}else {
					System.out.println("invalid");
				}
				break;
			case 3:
				double withdraw=sc.nextDouble();
				if(withdraw>0 && withdraw<=balance) {
				System.out.println("withdraw successfully");
				balance=balance-withdraw;
				}else {
					System.out.println("insufficient balance");
				}
				break;
			case 4:
				System.out.println("Thank You!");
				break;
				default:
					System.out.println("INVALID");
					break;
			}
		}while(choice !=4);
		sc.close();

	}

}
