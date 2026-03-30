import java.util.concurrent.Semaphore;

public class EvenOddWithSemaphore {
    private static final Semaphore oddSemaphore = new Semaphore(1);
    private static final Semaphore evenSemaphore = new Semaphore(0);

    public static void main(String[] args) {
        Thread oddThread = new Thread(EvenOddWithSemaphore::printOdd);
        Thread evenThread = new Thread(EvenOddWithSemaphore::printEven);

        oddThread.start();
        evenThread.start();
    }

    private static void printOdd() {
        for (int i = 1; i <= 10; i += 2) {
            try {
                oddSemaphore.acquire();
                System.out.println("Odd: " + i);
                evenSemaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private static void printEven() {
        for (int i = 2; i <= 10; i += 2) {
            try {
                evenSemaphore.acquire();
                System.out.println("Even: " + i);
                oddSemaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
