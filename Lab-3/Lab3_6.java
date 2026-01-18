import java.util.*;

public class Lab3_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a = ");
        int a = sc.nextInt();
        int number = a; 
        int reverse = 0;
        while (a != 0){
            reverse = (reverse * 10) + (a % 10);
            a = a / 10;
        }
        if (reverse == number){
            System.out.println(number + " is a palindrome");
        } else{
            System.out.println(number + " is not a palindrome");
        }
    }
}
