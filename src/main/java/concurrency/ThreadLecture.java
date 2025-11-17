package concurrency;

import java.util.concurrent.TimeUnit;

public class ThreadLecture {

    public static void main(String[] args) {
        var currentThread = Thread.currentThread();
        System.out.println(currentThread.getClass().getName());
        System.out.println(currentThread);
        printThreadState(currentThread);

        // Thread by extending Thread class
        SpadeThread spadeThread = new SpadeThread();
        // Thread by Runnable interface with lambda expression
        Runnable runnable = () -> {
            for (int i = 1; i <= 8; i++) {
                System.out.print(" ♦ ");
                try {
                    TimeUnit.MILLISECONDS.sleep(250);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        /*
        You can also pass an anonymous class, lambda expression,
        or a method reference to the Thread constructor, to
        create an instance of Thread.
         */
        Thread diamondThread = new Thread(runnable);
        // Thread by implementing Runnable interface
        ClubTask clubTask = new ClubTask();
        Thread clubThread = new Thread(clubTask);

        System.out.println("\n\nSynchronous execution:");
        spadeThread.run();
        hearts();

        System.out.println("\nAsynchronous execution:");
        spadeThread.start();
        diamondThread.start();
        clubThread.start();
        hearts();

    }

    public static void printThreadState(Thread thread) {
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("......... Thread ID: " + thread.getId());
        System.out.println("....... Thread Name: " + thread.getName());
        System.out.println("... Thread Priority: " + thread.getPriority());
        System.out.println("...... Thread State: " + thread.getState());
        System.out.println(".....- Thread Group: " + thread.getThreadGroup());
        System.out.println("... Thread Is Alive: " + thread.isAlive());
        System.out.println("----------------------------------------------------------------------------");
    }

    /**
     * The next block of code will help to visualize
     * concurrently run of threads.
     */
    public static void hearts() {
        for (int i = 1; i <= 3; i++) {
            System.out.print(" ♥ ");
            try {
                TimeUnit.SECONDS.sleep(1L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
