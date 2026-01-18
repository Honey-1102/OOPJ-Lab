public class Lab7_5{
	public static void main(String[] args) {
		FinalDemo sc = new FinalDemo();
		sc.Final();
	}
}
class FinalDemo{
	final int a = 10;
	void Final(){
		a = 20;
	}
}