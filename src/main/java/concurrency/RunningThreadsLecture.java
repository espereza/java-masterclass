package concurrency;

public class RunningThreadsLecture {

    public static void main(String[] args) {

        final Thread thread = new Thread(() -> {
            String name = Thread.currentThread().getName();
            System.out.println(name + " – should take 10 dots to run.");
            for (int i = 0; i < 10; i++) {
                System.out.print(". ");
                try {
                    Thread.sleep(500L);
                    System.out.println("Inside – Thread State = " + Thread.currentThread().getState());
                } catch (InterruptedException e) {
                    System.out.println("\nInside! – Whoops!! " + name + " interrupted.");
                    System.out.println("Inside! – Thread State = " + Thread.currentThread().getState());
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
        // Interrupt 'thread' only if it is taking longer than 3 seconds
        final long startStamp = System.currentTimeMillis();
        while (thread.isAlive()) {
            System.out.println("\nOutside – Waiting for thread to complete");
            try {
                Thread.sleep(1000L);
                System.out.println("Outside – Thread State = " + thread.getState());
                if (System.currentTimeMillis() - startStamp > 2000L) {
                    thread.interrupt();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("End – Thread State = " + thread.getState());
    }

}
