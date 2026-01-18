import java.util.Scanner;
public class metertofeet{
	public static void main(String[] args){

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter number in meter: ");
	double m=sc.nextDouble();

	double f=(m*3.28084);
	System.out.println(m+" "+"meters is equal to"+" "+f+" "+"feet");

	}
}