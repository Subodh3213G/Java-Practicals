// Simulating class A from package 'apack'
class A {
    public int publicVar = 100;
    protected int protectedVar = 200;
    private int privateVar = 300;

    public void showPrivate() {
        System.out.println("Private Variable: " + privateVar);
    }
}

// Simulating class B from package 'bpack' that extends A
class B extends A {
    public void display() {
        System.out.println("Accessing from class B (subclass):");
        System.out.println("Public Var: " + publicVar);        
        System.out.println("Protected Var: " + protectedVar);  
        // System.out.println("Private Var: " + privateVar);   
    }
}

// Simulating class C from package 'cpack' that creates object of A
class C {
    public void display() {
        A obj = new A();
        System.out.println("Accessing from class C (non-subclass):");
        System.out.println("Public Var: " + obj.publicVar);   
        // System.out.println("Protected Var: " + obj.protectedVar); 
        // System.out.println("Private Var: " + obj.privateVar);     
    }
}

// Simulating main class from package 'dpack'
public class ProtectedDemo {
    public static void main(String[] args) {
        B objB = new B();
        objB.display();

        System.out.println();

        C objC = new C();
        objC.display();
    }
}
