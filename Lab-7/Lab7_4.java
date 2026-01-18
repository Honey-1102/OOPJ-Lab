public class Lab7_4{
	public static void main(String[] args) {
		Super1 sc = new Super1();
		sc.print();
	}
}
class SuperDemo{
	int a = 10;
}
class Super1 extends SuperDemo{
	int a = 20;
	void print(){
		System.out.println(a);
		System.out.println(super.a);
	}
}