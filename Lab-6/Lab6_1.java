import java.util.*;
class Circle{
	double radius;
	public Circle(double radius){
        this.radius = radius;
	}
	
	 public double getArea() {
        return Math.PI * radius * radius;
    }

	}
	public class Lab6_1{
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);

		System.out.println("Please enter radius: ");

		double radius=sc.nextDouble();

	  	Circle circle=new Circle(radius);

        System.out.println("Area of Circle: " + circle.getArea());
    
	}
}