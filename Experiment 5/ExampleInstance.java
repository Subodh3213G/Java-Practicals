/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 5 
Questione No  :- 2 
*/ 
interface I1 {
}

interface I2 {
}

interface I3 extends I1, I2 {
}

interface I4 {
}

class X implements I3 {
}

class W extends X implements I4 {
}

// Main Class
public class ExampleInstance{
    public static void main(String[] args) {
        W obj = new W(); 

        
        System.out.println("obj is an instance of I1: " + (obj instanceof I1)); 
        System.out.println("obj is an instance of I2: " + (obj instanceof I2)); 
        System.out.println("obj is an instance of I3: " + (obj instanceof I3)); 
        System.out.println("obj is an instance of I4: " + (obj instanceof I4)); 
        System.out.println("obj is an instance of X: " + (obj instanceof X));  
        System.out.println("obj is an instance of W: " + (obj instanceof W));   
    }
}
