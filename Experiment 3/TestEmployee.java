import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 4
*/
class Employee {
    private String name;
    private double salary;

    public void getData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        name = scanner.nextLine();
        System.out.print("Enter Employee Salary: ");
        salary = scanner.nextDouble();
    }

    public void putData() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

public class TestEmployee {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.getData();
        emp.putData();
    }
}
