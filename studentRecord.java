package project3;

public class studentRecord {
	String studentName;
	int studentId;
	String courseName;
	double totalMarks;
	public studentRecord(String studentName,int studentId,double totalMarks,String courseName) {
		this.studentName=studentName;
		this.studentId=studentId;
		this.courseName=courseName;
		this.totalMarks=totalMarks;
		System.out.println("Student Record Created Successfully");
	}
	public void addMarks(double marks) {
		if(marks<=0) {
			System.out.println("invalid marks entered");
		}else {
		this.totalMarks=this.totalMarks+marks;
		 System.out.println("Marks updated"+this.totalMarks);
		}
	}public void calculateGrade(){
		if(this.totalMarks==0) {
			System.out.println("Fail");
		}else if(this.totalMarks>=90) {
			 System.out.println("A Grade"+this.totalMarks);
		}else if(this.totalMarks>=80 ) {
			 System.out.println("B Grade"+this.totalMarks);
		}else if(this.totalMarks>=70) {
			 System.out.println("C Grade"+this.totalMarks);
		}else if(this.totalMarks>=60){
			 System.out.println("D Grade"+this.totalMarks);
		}else {
			System.out.println("fail"+this.totalMarks);
		}
	}public void viewTotalMarks() {
		System.out.println("total marks are"+this.totalMarks);
	}
}
