package concurrency;

import java.util.concurrent.TimeUnit;

/**
 * <p>
 *     Besides extending the {@link Thread} class, you can create tasks, by implementing
 *     the {@link Runnable} interface.
 * </p>
 * <p>
 *     This method allows any class, to implement {@link Runnable}, meaning any class
 *     at all, can be used in a thread.
 * </p>
 * <p>
 *     This class will be passed to the Thread constructor, that accepts a
 *     {@link Runnable}.
 * </p>
 * <p>
 *     Advantages:
 * </p>
 * <ul>
 *     <li>
 *         You can extend any class and still implement {@link Runnable}. This
 *         gives you more flexibility in your design.
 *     </li>
 *     <li>
 *          Your class is loosely coupled to the Thread class, which makes it
 *          easier to maintain.
 *     </li>
 *     <li>
 *         Also, you can use anonymous classes, lambda expressions, or method
 *         references, to very quickly describe thread behaviour.
 *     </li>
 * </ul>
 * <p>
 *     Disadvantages:
 *     <li>
 *         You do have less control over the thread's behaviour and
 *         properties. In other words, you can't access the thread's
 *         methods and fields directly, form the run method.
 *     </li>
 * </p>
 */
public class ClubTask extends Club implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 20; i++) {
            System.out.print(club);
            try {
                TimeUnit.MILLISECONDS.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
