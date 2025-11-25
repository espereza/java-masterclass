package concurrency.challenges;

import util.ConsoleColors;

public class OddNumbersTask implements Runnable {

    public final int max;

    public OddNumbersTask(int max) {
        this.max = max;
    }

    public OddNumbersTask() {
        this(5);
    }

    @Override
    public void run() {
        int printed = 0;
        int i = 1;
        while (printed < max) {
            System.out.print(" " + ConsoleColors.ANSI_RED + i +
                        ConsoleColors.ANSI_RESET);
            printed++;
            i += 2;
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                System.out.println("\nOdd numbers task interrupted!");
                break;
            }
        }
    }
}
