public class newApp {
    public static void main(String[] args) {
        Square square = new Square(5, 7);
        Rectangle rectangle = new Rectangle(5, 9);
        square.squarePrint();
        rectangle.rectanglePrint();
    }
}

class Shape {
    int x;
    int y;

    Shape(int a, int b) {
        this.x = a;
        this.y = b;
    }

    int hit() {
        return this.x * this.y;
    }
}

class Square extends Shape {
    Square(int xa, int yb) {
        super(xa, yb);
    }

    void squarePrint() {
        System.out.println("the space of Square :" + hit());
    }
}

class Rectangle extends Shape {
    Rectangle(int xc, int xn) {
        super(xc, xn);
    }

    void rectanglePrint() {
        System.out.println("the rectangle of Square :" + hit());
    }
}