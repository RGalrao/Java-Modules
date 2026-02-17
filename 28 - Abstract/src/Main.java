public class Main{
    public static void main(String[] args){

    Circle circle = new Circle(3);
    Rectangle rectangle = new Rectangle(4,5);
    Triangle triangle = new Triangle(6,7);

    //abstract methods
    System.out.println(circle.area());
    System.out.println(rectangle.area());
    System.out.println(triangle.area());

    // concrete methods
    circle.display();
    triangle.display();
    rectangle.display();

    }
}