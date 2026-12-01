
public class Hierachical {
    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.displayShape();
        c.drawCircle();
        r.drawRectangle();
    }
}

class Shape {
    void displayShape() {
        System.out.println("I AM A SHAPE");
    }
}

class Circle extends Shape {
    void drawCircle() {
        System.out.println("Drawing circle");
    }
}

class Rectangle extends Shape {
    void drawRectangle() {
        System.out.println("Drawing rectangle");
    }
}
