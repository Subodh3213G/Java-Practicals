/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 6
*/
class Point {
    private int x, y;

    public Point() {
        this.x = 5;
        this.y = 5;
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    public void display() {
        System.out.println("Point: (" + x + ", " + y + ")");
    }
}


public class TestPoint {
    public static void main(String[] args) {

        Point p1 = new Point();
        System.out.print("Default Constructor: ");
        p1.display();

        Point p2 = new Point(10, 20);
        System.out.print("Parameterized Constructor: ");
        p2.display();

        Point p3 = new Point(p2);
        System.out.print("Copy Constructor: ");
        p3.display();
    }
}
