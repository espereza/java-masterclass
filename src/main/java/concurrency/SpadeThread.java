package concurrency;

/**
 * <p>
 *     This class demonstrates extending the {@link Thread} class.
 * </p>
 * <p>
 *     The new subclass overrides {@link Thread}'s run method, to provide the concurrent thread's task.
 * </p>
 * <p>
 *     Advantages:
 * </p>
 * <ul>
 *     <li>
 *         You have more control over the thread's behaviour and properties.
 *     </li>
 *     <li>
 *         You can access the thread´s methods and fields directly from your sub class.
 *     </li>
 *     <li>
 *         You can create a new thread for each task.
 *     </li>
 * </ul>
 * <p>
 *     Disadvantages:
 * </p>
 * <ul>
 *     <li>
 *         As you can only extend one class in Java, your subclass is highly coupled to
 *         the Thread class, which may make it difficult to maintain.
 *     </li>
 * </ul>
 */
public class SpadeThread extends Thread {

    /**
     * Provide thread's task.
     */
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.print(" ♠ ");
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
