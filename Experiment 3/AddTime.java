import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 5
*/
class Time {
    private int hours;
    private int minutes;
  
    public void getTime() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter hours: ");
        hours = scanner.nextInt();
        System.out.print("Enter minutes: ");
        minutes = scanner.nextInt();
    }
  
    public void displayTime() {
        System.out.println("Time: " + hours + " hours and " + minutes + " minutes");
    }

    public void sum(Time T1, Time T2) {
        this.minutes = T1.minutes + T2.minutes;
        this.hours = T1.hours + T2.hours + (this.minutes / 60);
        this.minutes %= 60;
    }
}

public class AddTime {
    public static void main(String[] args) {
        Time T1 = new Time();
        Time T2 = new Time();
        Time T3 = new Time();

        System.out.println("Enter first time:");
        T1.getTime();
        
        System.out.println("Enter second time:");
        T2.getTime();

        T3.sum(T1, T2);

        System.out.println("Total time:");
        T3.displayTime();
    }
}
