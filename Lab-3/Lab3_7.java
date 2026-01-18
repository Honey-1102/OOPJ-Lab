import java.util.*;
public class Lab3_7{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a: ");
		int a=sc.nextInt();
		System.out.print("Enter b: ");
		int b=sc.nextInt();
		int count=0,i,j;
		if(a==1){
			a++;
		}
		for(i=a;i<=b;i++){
			for(j=2;j<i;j++){
				if(i%j==0){
					count++;
				}
			}
			if(count==0){
				System.out.println(i);
			}
			count=0;
		}
	}
}