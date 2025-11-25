package concurrency.challenges;

public class ThreadChallenge {

    public static void main(String[] args) {

        Thread evenNumbersThread = new EvenNumbersThread();
        Runnable runnable = new OddNumbersTask();
        Thread oddNumbersThread = new Thread(runnable);

        evenNumbersThread.start();
        oddNumbersThread.start();

        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        oddNumbersThread.interrupt();
    }

}
