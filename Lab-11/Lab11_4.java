import java.util.*;
class even implements Runnable{
	public void run(){
	try{
		for (int i=0;i<20;i++ ) {
		if (i%2==0) {
			System.out.println("Even number="+i);

		}
		Thread.sleep(1000);
	 	}
	}
	catch(Exception e){
		System.out.println("inside exp"+e.toString());
	}

	}
}
class odd implements Runnable{
	public void run(){
	try{
		for (int i=0;i<20;i++ ) {
		if (i%2!=0) {
			System.out.println("Odd number="+i);
		}
		Thread.sleep(1000);
	 	}
	}
	catch(Exception e){
		System.out.println("inside exp"+e.toString());
	}
	
	}
}
public class Lab11_4{
public static void main(String[] args) throws Exception{
	Thread t1= new Thread(new even());

	Thread t2= new Thread(new odd());
	t1.start();
	t1.join();
	t2.start();
	}
}