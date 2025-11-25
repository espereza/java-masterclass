package concurrency.challenges;

import util.ConsoleColors;

public class EvenNumbersThread extends Thread {

    public final int max;

    public EvenNumbersThread(int max) {
        this.max = max;
    }

    public EvenNumbersThread() {
        this(5);
    }

    @Override
    public void run() {
        int printed = 0;
        int i = 2;
        while (printed < max) {
            System.out.print(" " + ConsoleColors.ANSI_BLUE + i +
                        ConsoleColors.ANSI_RESET);
            printed++;
            i += 2;
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                System.out.println("\nEven numbers thread interrupted!");
                break;
            }
        }
    }
}
