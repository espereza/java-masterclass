package concurrency;

public class RunningThreadsLecture {

    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            String name = Thread.currentThread().getName();
            System.out.println(name + " should take 10 dots to run.");
            for (int i = 0; i < 10; i++) {
                System.out.print(". ");
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    System.out.println("\nWhoops!! " + name + " interrupted.");
                    return;
                }
            }
            System.out.println("\n" + name + " completed.");
        });

        System.out.println("Main thread running");
        try {
            System.out.println("Main thread paused for one second");
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(thread.getName() + " starting");
        thread.start();
        System.out.println("Main thread would continue here");
        // Interrupt 'thread'
        try {
            // Give some time 'thread' to run
            Thread.sleep(2000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread.interrupt();
    }

}
