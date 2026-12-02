package project3;

import java.util.Scanner;

public class mobile_unlock_system {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter correct password:");
		long Correct_password=sc.nextLong();
		int attempts=3;
		do {
			System.out.println("enter password:");
			long password=sc.nextLong();
			if(password==Correct_password) {
				System.out.println("Mobile Unlocked");
				break;
			}else {
				attempts--;
				if(attempts>0) {
				System.out.println("password incorrect try again");
				}else {
					System.out.println("Mobile locked");
				}
				
			}
		}while(attempts>0);
		
		sc.close();
	}

}
