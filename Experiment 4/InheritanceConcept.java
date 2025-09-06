/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 4 
Questione No  :- 5
*/
class Employee {
    protected String name;
    protected int empId;
    protected double salary;


    public Employee(String name, int empId, double salary) {
        this.name = name;
        this.empId = empId;
        this.salary = salary;
    }

   
    public void displayInfo() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}


class Manager extends Employee {
    private String department;

   
    public Manager(String name, int empId, double salary, String department) {
        super(name, empId, salary); 
        this.department = department;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
    }
}


class Developer extends Employee {
    private String programmingLanguage;

 
    public Developer(String name, int empId, double salary, String programmingLanguage) {
        super(name, empId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}


public class InheritanceConcept {
    public static void main(String[] args) {
        
        Manager mgr = new Manager("Alice Johnson", 101, 80000, "IT");
        
        
        Developer dev = new Developer("Bob Smith", 102, 70000, "Java");

   
        System.out.println("Manager Details:");
        mgr.displayInfo();

        System.out.println("\nDeveloper Details:");
        dev.displayInfo();
    }
}

