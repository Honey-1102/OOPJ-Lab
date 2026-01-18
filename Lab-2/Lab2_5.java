import java.util.Scanner;
public class Lab2_5{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.println("Enter a number: ");
		int a=sc.nextInt(0);

		System.out.println("Enter a number: ");
		int b=sc.nextInt(1);

		System.out.println("Enter a number: ");
		int c=sc.nextInt(2);

		int largest;

		if(a>b && a>c){
			largest=a;
			}
			
		else{
			largest=c;
		}

		else if(b>a && b>c){
			largest=b;
			}

		else{
			largest=c;
			}

		System.out.println("The largest number is: " + largest);
	}
}