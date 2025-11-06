// Product Interface
interface Shape {
    void draw();
}

// Concrete Shape classes
class Circle implements Shape {
    public void draw() { System.out.println("Drawing Circle"); }
}

class Rectangle implements Shape {
    public void draw() { System.out.println("Drawing Rectangle"); }
}

class Square implements Shape {
    public void draw() { System.out.println("Drawing Square"); }
}

// Factory Class — decides which shape object to create
class ShapeFactory {
    public static Shape getShape(String type) {
        if (type.equalsIgnoreCase("circle")) return new Circle();
        if (type.equalsIgnoreCase("rectangle")) return new Rectangle();
        if (type.equalsIgnoreCase("square")) return new Square();
        return null;
    }
}

public class FactoryMethodDemo {
    public static void main(String[] args) {
        Shape s1 = ShapeFactory.getShape("circle");
        Shape s2 = ShapeFactory.getShape("rectangle");
        Shape s3 = ShapeFactory.getShape("square");

        s1.draw();
        s2.draw();
        s3.draw();
    }
}
