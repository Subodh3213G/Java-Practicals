/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 4 
Questione No  :- 4
*/
class Shape {

    public double volume(double side) {
        return Math.pow(side, 3);
    }

    
    public double volume(double length, double width, double height) {
        return length * width * height;
    }

    
    public double volume(double radius, boolean isSphere) {
        if (isSphere) {
            return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        }
        return 0; 
    }
}

public class FindVolume {
    public static void main(String[] args) {
        Shape shape = new Shape();

       
        double cubeVolume = shape.volume(5); 
        double cuboidVolume = shape.volume(10, 6, 4); 
        double sphereVolume = shape.volume(7, true); 

        
        System.out.println("Volume of Cube: " + cubeVolume);
        System.out.println("Volume of Rectangular Cuboid: " + cuboidVolume);
        System.out.println("Volume of Sphere: " + sphereVolume);
    }
}
