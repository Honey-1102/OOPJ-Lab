class Circle {
    private double radius;
    
    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }
    
    // Method to calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    public static void main(String[] args) {
        Circle circle = new Circle(5.0); // Creating a Circle object with radius 5.0
        System.out.println("Area of Circle: " + circle.getArea());
    }
}
