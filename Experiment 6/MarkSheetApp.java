// Student class
class Student {
    private String regNo;
    private String name;

    public Student(String regNo, String name) {
        this.regNo = regNo;
        this.name = name;
    }

    public String getRegNo() {
        return regNo;
    }

    public String getName() {
        return name;
    }
}

// Result class
class Result {
    private Student student;
    private int[] marks;
    private int total;
    private double average;
    private String grade;

    public Result(Student student, int[] marks) {
        this.student = student;
        this.marks = marks;
        calculateResult();
    }

    private void calculateResult() {
        total = 0;
        for (int mark : marks) {
            total += mark;
        }
        average = total / (double) marks.length;

        if (average >= 90) grade = "A+";
        else if (average >= 75) grade = "A";
        else if (average >= 60) grade = "B";
        else if (average >= 40) grade = "C";
        else grade = "F";
    }

    public void printMarkSheet() {
        System.out.println("------ Mark Sheet ------");
        System.out.println("Reg No : " + student.getRegNo());
        System.out.println("Name   : " + student.getName());
        System.out.println("Marks  : ");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Total  : " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade  : " + grade);
        System.out.println("------------------------\n");
    }
}

// Main class
public class MarkSheetApp {
    public static void main(String[] args) {
        // Create students
        Student s1 = new Student("2023A001", "Alice");
        Student s2 = new Student("2023A002", "Bob");

        // Marks for each student
        int[] marks1 = {85, 78, 92};
        int[] marks2 = {40, 55, 60};

        // Generate results
        Result r1 = new Result(s1, marks1);
        Result r2 = new Result(s2, marks2);

        // Print mark sheets
        r1.printMarkSheet();
        r2.printMarkSheet();
    }
}
