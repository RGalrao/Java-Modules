import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args){

        // Timer = Class that schedules tasks at specific times or periodically (nots, updates, repetitive actions)
        // Timer Task = task that will be executed by Timer

        Timer timer = new Timer();

        TimerTask task = new TimerTask() {

            int count = 3;                               // nr de reps

            @Override
            public void run() {
                System.out.println("Hello!");
                count--;                                // por cada rep retirar 1
                if (count <= 0){                        // as 3 reps acaba
                    System.out.println("canceled.");
                    timer.cancel();
                }
            }
        };
                            //delay      period(intervalo)
        timer.schedule(task, 3000, 1000);

    }
}
