// Custom thread class that extends Thread
class MyThread extends Thread {
    public void run() {
        // Loop to print numbers with a delay
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " - Count: " + i);
            try {
                // Sleep for 1000 milliseconds (1 second)
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(getName() + " was interrupted.");
            }
        }
    }
}

// Main class to run the thread
public class SleepDemo {
    public static void main(String[] args) {
        // Create thread object
        MyThread t1 = new MyThread();
        
        // Start the thread
        t1.start();
        
        // Main thread also sleeps and prints something
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Main thread - tick " + i);
                Thread.sleep(1500); // Sleep for 1.5 seconds
            }
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }
    }
}
