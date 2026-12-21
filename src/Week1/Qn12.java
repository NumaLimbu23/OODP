package week1;

public class Qn12 {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(12.5, 4.0);
        System.out.println(rect);
    }
}

class Rectangle {
    double width;
    double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle [Width = " + width + ", Height = " + height + "]";
    }
}