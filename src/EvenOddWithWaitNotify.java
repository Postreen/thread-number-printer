public class EvenOddWithWaitNotify {
    private static final Object lock = new Object();
    private static boolean isOddTurn = true;
    private static final int MAX = 10;

    public static void main(String[] args) {

        Thread oddThread = new Thread(EvenOddWithWaitNotify::printOdd);
        Thread evenThread = new Thread(EvenOddWithWaitNotify::printEven);

        oddThread.start();
        evenThread.start();
    }

    private static void printOdd() {
        for (int i = 1; i <= MAX; i += 2) {
            synchronized (lock) {
                while (!isOddTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("Odd: " + i);
                isOddTurn = false;
                lock.notify();
            }
        }
    }

    private static void printEven() {
        for (int i = 2; i <= MAX; i += 2) {
            synchronized (lock) {
                while (isOddTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("Even: " + i);
                isOddTurn = true;
                lock.notify();
            }
        }
    }
}
