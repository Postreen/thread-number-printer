import java.util.concurrent.locks.LockSupport;

public class EvenOddWithLockSupport {
    private static Thread oddThread;
    private static Thread evenThread;
    private static final int MAX = 10;

    public static void main(String[] args) {

        oddThread = new Thread(() -> {
            for (int i = 1; i <= MAX; i += 2) {
                System.out.println("Odd: " + i);
                LockSupport.unpark(evenThread);

                if (i < MAX - 1) {
                    LockSupport.park();
                }
            }
        });

        evenThread = new Thread(() -> {
            for (int i = 2; i <= MAX; i += 2) {
                LockSupport.park();
                System.out.println("Even: " + i);
                LockSupport.unpark(oddThread);
            }
        });

        oddThread.start();
        evenThread.start();
    }
}
