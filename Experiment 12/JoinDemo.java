// Class that implements Runnable
class MyRunnable implements Runnable {
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Child thread - Count: " + i);
                Thread.sleep(1000); // Pause for 1 second
            }
        } catch (InterruptedException e) {
            System.out.println("Child thread interrupted.");
        }
    }
}

public class JoinDemo {
    public static void main(String[] args) {
        // Create Runnable object
        MyRunnable myRunnable = new MyRunnable();
        
        // Create Thread object and pass Runnable
        Thread t = new Thread(myRunnable);
        
        // Start the thread
        t.start();

        try {
            // Main thread waits for child thread to finish
            t.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        // This will run only after the child thread finishes
        System.out.println("Main thread: Child thread has finished.");
    }
}
