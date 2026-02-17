public class Main {
    public static void main(String[] args) {

        // Enables a program to run multiple threads concurrently (at the same time)
        // Thread = a set of instructions that run independently
        // Useful for background tasks or time-consuming operations

        System.out.println("Game Started!");

        Thread thread1 = new Thread(new MyRunnable("PING")); // anonymous runnable object
        thread1.start();


        Thread thread2 = new Thread(new MyRunnable("PONG")); // running concurrently (at the same time)
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted");
        }

        System.out.println("Game Over.");
    }
}
