import java.util.Scanner;
public class Lab3_1{
	public static void main(String[] args){

		Scanner sc= new Scanner(System.in);

		double m1, m2, m3, m4, m5;

		System.out.println("Enter marks for subject 1: ");
		m1=sc.nextDouble();

		System.out.println("Enter marks for subject 2: ");
		m2=sc.nextDouble();

		System.out.println("Enter marks for subject 3: ");
		m3=sc.nextDouble();

		System.out.println("Enter marks for subject 4: ");
		m4=sc.nextDouble();

		System.out.println("Enter marks for subject 5: ");
		m5=sc.nextDouble();

		double totalmarks=m1 + m2 + m3 + m4 + m5;
		double percentage=(totalmarks/500)*100;

		System.out.println("Percentage is: " + percentage);

		if(percentage >= 60){
			System.out.println("Division: First Division");
			}
		else if(percentage >= 50){
            System.out.println("Division: Second Division");
			} 
		else if (percentage >= 40){
            System.out.println("Division: Third Division");
        	} 
        else{
            System.out.println("Division: Fail");
        }
	}
}