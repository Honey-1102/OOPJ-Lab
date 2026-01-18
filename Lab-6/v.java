class Complex {
    private double real;
    private double imaginary;

    // Default constructor
    public Complex() {
        this.real = 0;
        this.imaginary = 0;
    }

    // Parameterized constructor
    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Copy constructor
    public Complex(Complex other) {
        this.real = other.real;
        this.imaginary = other.imaginary;
    }

    // Method to add two Complex numbers
    public Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imaginary + other.imaginary);
    }

    // Method to display the Complex number
    public void display() {
        System.out.println(this.real + " + " + this.imaginary + "i");
    }

    public static void main(String[] args) {
        Complex num1 = new Complex(3.5, 2.5);
        Complex num2 = new Complex(1.5, 4.5);

        Complex sum = num1.add(num2);

        System.out.print("Sum: ");
        sum.display();
    }
}








class ObjectCounter {
    // Static variable to count the number of objects
    private static int count = 0;
    
    // Constructor increments the count
    public ObjectCounter() {
        count++;
    }
    
    // Static method to get the count of objects
    public static int getCount() {
        return count;
    }
    
    public static void main(String[] args) {
        // Creating objects
        ObjectCounter obj1 = new ObjectCounter();
        ObjectCounter obj2 = new ObjectCounter();
        ObjectCounter obj3 = new ObjectCounter();
        
        // Printing the number of objects created
        System.out.println("Number of objects created: " + ObjectCounter.getCount());
    }
}










// Java program to demonstrate the use of this keyword
class Example {
    int instanceVar; // Instance variable
    static int staticVar = 100; // Static variable

    // Constructor using 'this' to differentiate instance variable from parameter
    Example(int instanceVar) {
        this.instanceVar = instanceVar; 
    }

    // Method using 'this' to call another method
    void show() {
        System.out.println("Instance Variable: " + this.instanceVar);

        // Can access static variable directly or using class name
        System.out.println("Static Variable (using class name): " + Example.staticVar);

        // Uncommenting the below line will cause an error
        // System.out.println("Static Variable (using this): " + this.staticVar); // ❌ ERROR
    }

    // Static method trying to use 'this' (Will cause an error if uncommented)
    static void staticMethod() {
        // System.out.println("Static Method: " + this.instanceVar); // ❌ ERROR
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {
        Example obj = new Example(50);
        obj.show();
    }
}
