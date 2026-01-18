import java.util.*;
class student{
	int id_no;
	int no_of_subjects_registered;
	String subject_code[];
	int sub_credit[];
	String grade_obtained[];
	double spi;


public student(int id_no, int no_of_subjects_registered, String subject_code[], int sub_credit[], String grade_obtained[]){
	this.id_no=id_no;
	this.no_of_subjects_registered=no_of_subjects_registered;
	this.subject_code=subject_code;
	this.sub_credit=sub_credit;
	this.grade_obtained=grade_obtained;
}



public int grade_obtained(String grade_obtained){
	if(grade_obtained.equals("A") || grade_obtained.equals("a")){
		return 10;
	}
	else if(grade_obtained.equals("B") || grade_obtained.equals("b")){
		return 9;
	}
	else if(grade_obtained.equals("C") || grade_obtained.equals("c")){
		return 8;
	}
	else if(grade_obtained.equals("D") || grade_obtained.equals("d")){
		return 7;
	}
	else if(grade_obtained.equals("E") || grade_obtained.equals("e")){
		return 2;
	}
	else if(grade_obtained.equals("F") || grade_obtained.equals("f")){
		return 0;
	}
	else{
		return -1;
	}
}

public void Calculate_spi(){
	int total_points=0;
	int total_credit=0;

	for (int i=0;i<no_of_subjects_registered;i++) {
		total_credit += sub_credit[i];
		total_points += sub_credit[i]*grade_obtained(grade_obtained[i]);
	}

	this.spi= (double)total_points/total_credit;
	System.out.println("SPI=" + this.spi);
}

}
public class Lab7_1{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("Enter no. of student: ");
		int s = sc.nextInt();

		student[] arr = new student[s];
		for (int i=0;i<s;i++){

		System.out.print("Enter Id no: ");
		int id_no = sc.nextInt();

		System.out.print("Enter no of subjects registered: ");
		int no_of_subjects_registered = sc.nextInt();

		String subject_code[]= new String[no_of_subjects_registered];
		int sub_credit[]= new int[no_of_subjects_registered];
		String grade_obtained[]= new String[no_of_subjects_registered];


		for(int n=0;n<no_of_subjects_registered;n++){
			System.out.print("Enter Subject Code: ");
            subject_code[n] = sc.next();

            System.out.print("Enter Subject Credit: ");
            sub_credit[n] = sc.nextInt();

            System.out.print("Enter Grade Obtained: ");
            grade_obtained[n] = sc.next();

            System.out.println();
		}

		arr[i] = new student(id_no, no_of_subjects_registered, subject_code, sub_credit, grade_obtained);
		arr[i].Calculate_spi();
			
		}

		
	}
}