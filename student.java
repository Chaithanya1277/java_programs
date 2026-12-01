package project3;

import java.util.Scanner;

public class student {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter student name:");
		String studentName=sc.nextLine();
		System.out.println("enter studentId:");
		int studentId=sc.nextInt();
		sc.nextLine();
		System.out.println("enter Course name:");
		String CourseName=sc.nextLine();
		System.out.println("enter Marks:");
		int totalMarks=sc.nextInt();
		studentRecord s=new studentRecord(studentName,studentId,totalMarks,CourseName);
		boolean options=true;
		while(options) {
			System.out.println("select menu options:");
			System.out.println("1.add more marks");
			System.out.println("2.Calculate grade");
			System.out.println("3.view total marks");
			System.out.println("4.Exit");
			int Choice=sc.nextInt();
			switch (Choice){
			case 1:
				System.out.println("enter mark");
				double marks=sc.nextDouble();
				s.addMarks(marks);
				break;
			case 2:
				s.calculateGrade();
				break;
			case 3:
				s.viewTotalMarks();
				break;
			case 4:
				System.out.println("Thank You! Result Processing Completed");
				options=false;
				break;
				default :
					System.out.println("invalid option");		
			}
			
		}sc.close();
	}

}
