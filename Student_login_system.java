package project3;

import java.util.Scanner;

public class Student_login_system {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String correct_username="chaithu";
		int correct_password=23456;
		int attempts=3;
		do {
			System.out.println("enter username:");
			String username=sc.nextLine();
			System.out.println("enter password:");
			int password=sc.nextInt();
			sc.nextLine();
			if(username.equals(correct_username) && password==correct_password) {
				System.out.println("Welcome Student");
				break;
			}else {
			attempts--;
			if(attempts>0) {
			System.out.println("try again you have remaining" + attempts + "attempts");
			System.out.println("enter again");
			
			}else {
				System.out.println("Try After 24 Hours Later");
			}
			}
		}while(attempts>0);
		sc.close();

	}

}
