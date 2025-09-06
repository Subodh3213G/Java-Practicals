/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 4 
Questione No  :- 3
*/
class Shape {

    public double area(double side) {
        return side * side;
    }


    public double area(double length, double width) {
        return length * width;
    }


    public double area(double base, double height, boolean isTriangle) {
        if (isTriangle) {
            return 0.5 * base * height;
        }
        return 0;
    }
}

public class FindArea {
    public static void main(String[] args) {
        Shape shape = new Shape();

        
        double squareArea = shape.area(5); 
        double rectangleArea = shape.area(10, 6); 
        double triangleArea = shape.area(8, 4, true); 

        
        System.out.println("Area of Square: " + squareArea);
        System.out.println("Area of Rectangle: " + rectangleArea);
        System.out.println("Area of Triangle: " + triangleArea);
    }
}
