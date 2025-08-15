package Modifier.HomeWork;

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(7);

        System.out.println("Radius: " + c.getRadius());
        System.out.println("Area: " + Circle.area(c.getRadius()));
        System.out.println("Circumference: " + Circle.circumference(c.getRadius()));
    }
}
