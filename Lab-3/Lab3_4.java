import java.util.*;
public class Lab3_4{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int count=0,i=1;
	System.out.print("Enter a = ");
			int a = sc.nextInt();
		if(a<1){
            System.out.print("a is not prime");
        }
        else{
        	while(i<=a){
        		if(a%i==0){
        			count=count+1;
        			i++;
        		}
        	}
         if(count>2){
            System.out.print("a is not prime");
        }
        else{
            System.out.print("a is prime");
        	}
    	}
	}
}