import java.util.Scanner;
public class Lab2_2{

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first number: ");
		double num1=sc.nextDouble();

		System.out.println("Enter second number: ");
		double num2=sc.nextDouble();

		System.out.println("Enter operation (add, subtract, multiply, divide): ");
		String operation=sc.next();

		double res=0;

		switch(operation){
		case "add":
			res=num1 + num2;
			break;

		case "subtract":
			res=num1 - num2;
			break;

		case "multiply":
			res=num1 * num2;
			break;

		case "divide":
			res=num1/num2;
			break;

		default:
			System.out.println("Invalid operation.");
			break;
		}

		System.out.println("Result: " + res);

	}	
}