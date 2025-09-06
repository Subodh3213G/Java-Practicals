public class SumWithoutSync {
    static Integer sum = 0; // Shared Integer object

    public static void main(String[] args) {
        Thread[] threads = new Thread[10];

        // Create and start 10 threads
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                sum = sum + 1; // Not synchronized
            });
            threads[i].start();
        }

        // Wait for all threads to complete
        for (int i = 0; i < 10; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Final sum (without sync): " + sum);
    }
}
