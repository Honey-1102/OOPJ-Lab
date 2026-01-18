import java.util.Scanner;
public class Lab3_3{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);
		
		int max, max1;
		int n1, n2, n3;

		System.out.println("Enter n1: ");
		n1=sc.nextInt();

		System.out.println("Enter n2: ");
		n2=sc.nextInt();

		System.out.println("Enter n3: ");
		n3=sc.nextInt();

		max1=(n1>n2)?n1:n2;

		max=(max1>n3)?max1:n3;

		System.out.println("Maximum number is: " + max);
	}
}