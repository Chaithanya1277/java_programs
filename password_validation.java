package project3;

import java.util.Scanner;

public class password_validation {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter password:");
		int attempts=3;
		do {
			String password=sc.nextLine();
			if(password.length()>=8 && password.matches(".*[A-Z].*") && password.matches(".*[a-z].*") && password.matches(".*[0-9].*") && password.matches(".*[a-zA-z0-9].*")) {
				System.out.println("Valid Password");
				break;
			}else
				attempts--;
			if(attempts>0) {
				System.out.println("enter password again:");
			}else {
				System.out.println("invalid password");
			}
		}while(attempts>0);
		sc.close();
	}

}
