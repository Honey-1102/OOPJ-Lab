import java.util.Scanner;
public class sqpattern{
	public static void main(String[] args) {
		
		System.out.println("Please Enter Number = ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

		int i;
		int j;

		for (i=0;i<=n;i++){
			for(j=0;j<=n;j++){
			System.out.print("* ");
			}	
		System.out.println();
		}
	}

}