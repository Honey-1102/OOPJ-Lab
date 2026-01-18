import java.util.Scanner;
public class inverseladder{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Please enter number: ");
		int n= sc.nextInt();

		int i,j;

		for (i=n;i>=n;i--){
			for (j=n;j<=i;j++){
				System.out.print("* ");
			}
			System.out.println(" ");
		}
	}
}