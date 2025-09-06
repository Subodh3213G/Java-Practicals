import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 3
*/
public class TestCartesianPoint{
    public static void main(String[] args){
        CartesianPoint point1 =new CartesianPoint(45,10);
        point1.display();

        point1.move(7,5);
        point1.display();

        point1.move(5);
        point1.display();

        CartesianPoint point2 =new CartesianPoint(10);
        point2.display();
    }//main()
}//class end 

class CartesianPoint{
    private int x;
    private int y;

    public CartesianPoint(int a,int b){
        this.x=a;
        this.y=b;
    }//CartesianPoint()

    public CartesianPoint(int value){
        this.x=value;
        this.y=value;
    }//CartesianPoint()

    public int getX(){
        return x;
    }//getX()
    
    public int getY(){
        return y;
    }//getY()
    
    public void move(int i,int j){
        this.x=i;
        this.y=j;
    }//move()

    public void move(int i){
        this.x=i;
        this.y=i;
    }//move()
    
    public void display(){
        System.out.println("Cartesian Point :("+x+","+y+")");
    }//display()
}//class CartesianPoint