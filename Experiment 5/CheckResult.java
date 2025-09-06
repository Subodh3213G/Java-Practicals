import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 5 
Questione No  :- 3 
*/ 
interface Exam {
    boolean Pass(int mark);
}


interface Classify {
    String Division(int average); 
}


class Result implements Exam, Classify {
    
 
    @Override
    public boolean Pass(int mark) {
        return mark >= 50; 
    }
    @Override
    public String Division(int average) {
        if (average >= 60) {
            return "First";
        } else if (average >= 50) {
            return "Second";
        } else {
            return "No division";
        }
    }
}

// Main Class
public class CheckResult {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        Result studentResult = new Result();
        
        System.out.print("Enter student marks: ");
        int marks = scanner.nextInt();

        
        boolean passed = studentResult.Pass(marks);
        System.out.println("Passed: " + passed);

        System.out.print("Enter student's average marks: ");
        int average = scanner.nextInt();

        String division = studentResult.Division(average);
        System.out.println("Division: " + division);

        scanner.close();
    }
}

