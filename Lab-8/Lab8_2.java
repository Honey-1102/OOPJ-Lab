import java.util.*;
interface A{
	int a=0;
	public void displaya();
	
}
interface A1 extends A{
	int a1=1;
	public void displaya1();
}
interface A2 extends A{
	int a2=2;
	public void displaya2();
	
}
interface A12 extends A1,A2{
	int a12=12;
	public void displaya12();
}

class B implements A12{
	public void displaya(){
		System.out.println(a);
	}
	public void displaya1(){
		System.out.println(a1);
	}
	public void displaya2(){
		System.out.println(a2);
	}
	public void displaya12(){
		System.out.println(a12);
	}
	
}
public class Lab8_2{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		B b1=new B();
		b1.displaya();
		b1.displaya1();
		b1.displaya2();
		b1.displaya12();

	}
}