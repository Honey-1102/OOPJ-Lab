import java.util.Scanner;
public class Lab4_1{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter a line: ");
		String s1=sc.nextline();

		for (int i=0;i<=s1.lenght();i++){
			char ch=s1.charAt(i);

			int vowelcount,
			int consonantcount;

			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
		{
			vowelcount++;
		}

	
		else{
			consonantcount++;
		}

	}
				
		System.out.println(vowelcount);
		System.out.println(consonantcount);
	}
} 