import java.util.*;
public class Lab5_2{
	 public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string = ");
		String s1 = sc.nextLine();
		for(int i=0;i<s1.length();i++){
			for(int j=0;j<=i;j++){
				System.out.print(s1.charAt(j));
			}
			System.out.println();
		}
	}
}