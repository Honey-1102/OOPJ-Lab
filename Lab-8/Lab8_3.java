import java.util.*;
interface Transport{
	public void deliver();
}
abstract class Animal{
	public abstract void display();
}
class Tiger extends Animal{
	public  void display(){
		System.out.println("tiger");
	}
}
class Camel extends Animal implements Transport{
	public  void display(){
		System.out.println("camel");
	}
	public void deliver(){
		System.out.println("camelsssss");
	}
}
class Deer extends Animal{
	public  void display(){
		System.out.println("deer");
	}
}
class Donkey extends Animal implements Transport{
	public  void display(){
		System.out.println("donkey");
	}
	public void deliver(){
		System.out.println("donkeysssss");
	}
}
public class Lab8_3{
public static void main(String[] args) {
	Animal a[]= new Animal[4];
	a[0]=new Tiger();
	a[1]=new Camel();
	a[2]=new Deer();
	a[3]=new Donkey();


	a[0].display();
	a[1].display();
	((Transport)a[1]).deliver();
	a[2].display();
	a[3].display();
	((Transport)a[3]).deliver();
	}
}