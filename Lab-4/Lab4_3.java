import java.util.Scanner;
public class Lab4_3{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);

		int arr[] = new int[n];
		int n;

		System.ou.println("Enter size of an array: ");
		int n=sc.nextInt();

		for (int i=0;i<n;i++){
			System.out.println("Enter array elements: ");
			arr[i]=sc.nextInt();
		}
		System.out.println("Normal array: ");
		for (int i=0;i<n;i++){
			System.out.println(arr[i]);			
		}
		System.out.println("Reversed array: ");
		for (int i=n-1;i>=0;i--){
			System.out.println(arr[i]);	
		}

	}

}