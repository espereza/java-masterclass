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
                } catch (InterruptedException e) {
                    System.out.println("\nWhoops!! " + name + " interrupted.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println("\n" + name + " completed.");
        });

        final Thread threadInstall = new Thread(() -> {
            try {
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(250L);
                    System.out.println("Installation Step " + (i + 1) + " is completed.");
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "ThreadInstall");

        Thread threadMonitor = new Thread(() -> {
            final long startStamp = System.currentTimeMillis();
            while (thread.isAlive()) {
                try {
                    Thread.sleep(1000L);
                    if (System.currentTimeMillis() - startStamp > 8000L) {
                        thread.interrupt();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        System.out.println(thread.getName() + " starting");
        thread.start();
        threadMonitor.start();
        /*
        This method lets create task dependencies, waiting until
        a previous asynchronous task finishes, before any thread
        will be launched.
         */
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if (!thread.isInterrupted()) {
            threadInstall.start();
        } else {
            System.out.println("Previous thread was interrupted, " + threadInstall.getName() +
                    " can't run.");
        }
    }

}
