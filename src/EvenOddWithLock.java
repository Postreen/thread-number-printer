import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class EvenOddWithLock {

    private static final ReentrantLock lock = new ReentrantLock();
    private static final Condition oddCondition = lock.newCondition();
    private static final Condition evenCondition = lock.newCondition();

    private static boolean isOddTurn = true;

    public static void main(String[] args) {
        Thread oddThread = new Thread(EvenOddWithLock::printOdd);
        Thread evenThread = new Thread(EvenOddWithLock::printEven);

        oddThread.start();
        evenThread.start();
    }

    private static void printOdd() {
        for (int i = 1; i <= 10; i += 2) {
            lock.lock();
            try {
                while (!isOddTurn) {
                    oddCondition.await();
                }

                System.out.println("Odd: " + i);
                isOddTurn = false;
                evenCondition.signal();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } finally {
                lock.unlock();
            }
        }
    }

    private static void printEven() {
        for (int i = 2; i <= 10; i += 2) {
            lock.lock();
            try {
                while (isOddTurn) {
                    evenCondition.await();
                }

                System.out.println("Event: " + i);
                isOddTurn = true;
                oddCondition.signal();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } finally {
                lock.unlock();
            }
        }
    }
}
