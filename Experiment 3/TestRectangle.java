import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 2
*/
public class TestRectangle{
    public static void main(String[] args){
        
        Rectangle r1= new Rectangle(4,40);
        Rectangle r2= new Rectangle(3.5,35.9);

        System.out.println("Racangle 1");
        System.out.println("width"+r1.width);
        System.out.println("height"+r1.height);
        System.out.println("Area of 4 and 40 ="+r1.getArea());        
        System.out.println("Perimeter of 4 and 40 ="+r1.getPerimeter());

        System.out.println();
        
        System.out.println("Racangle 2");
        System.out.println("width"+r2.width);
        System.out.println("height"+r2.height);
        System.out.println("Area of 3.5 and 35.9 ="+r2.getArea());        
        System.out.println("Perimeter of 3.5 and 35.9 ="+r2.getPerimeter());  
    }//main()
}//class end

class Rectangle{
    double width;
    double height;
    public Rectangle(){
        this.width=1;
        this.height=1;
    }//Rectangle()
    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }//Rectangle(with argument)
    public double getArea(){
        return width*height;
    }//getArea()
    public double getPerimeter(){
        return 2*(width+height);
    }//getPerimeter()
}//class Rectangle