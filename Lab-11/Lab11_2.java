import java.util.*;
class Goodmorning implements Runnable{
	public void run(){
	try{
		for (int i=0;i<10 ;i++ ) {
		System.out.println("Good Morning");
		Thread.sleep(1000);
	 	}

	}
	catch(Exception e){
		System.out.println("inside exp"+e.toString());
	}
}
	
}
class Goodafternoon implements Runnable{
	public void run(){
	try{
		for (int i=0;i<10 ;i++ ) {
		System.out.println("Good Afternoon");
		Thread.sleep(3000);
	 	}

	}
	catch(Exception e){
		System.out.println("inside exp"+e.toString());
	}
}

}

public class Lab11_2{
public static void main(String[] args){
	Thread t1=new Thread(new Goodmorning());
	t1.start();

	Thread t2=new Thread(new Goodafternoon());
	t2.start();
	}
}