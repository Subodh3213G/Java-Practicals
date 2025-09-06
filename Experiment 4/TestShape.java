import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 4 
Questione No  :- 6
*/
class Shape {
    protected double dimension1, dimension2;


    public void getData(double d1, double d2) {
        dimension1 = d1;
        dimension2 = d2;
    }


    public void displayArea() {
        System.out.println("Area computation is specific to the shape.");
    }
}
class Triangle extends Shape {

    @Override
    public void displayArea() {
        double area = 0.5 * dimension1 * dimension2;
        System.out.println("Area of Triangle: " + area);
    }
}

class Rectangle extends Shape {
   
    @Override
    public void displayArea() {
        double area = dimension1 * dimension2;
        System.out.println("Area of Rectangle: " + area);
    }
}

public class TestShape {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

      
        Triangle triangle = new Triangle();
        System.out.print("Enter base and height of Triangle: ");
        double base = scanner.nextDouble();
        double height = scanner.nextDouble();
        triangle.getData(base, height);
        triangle.displayArea();

        System.out.println();

        Rectangle rectangle = new Rectangle();
        System.out.print("Enter length and width of Rectangle: ");
        double length = scanner.nextDouble();
        double width = scanner.nextDouble();
        rectangle.getData(length, width);
        rectangle.displayArea();

        scanner.close();
    }
}
