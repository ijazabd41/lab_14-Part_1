public class Task1Multithreading {
    public static void main(String[] args) throws InterruptedException {
        Thread numbers = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
                sleepSilently(80);
            }
        }, "Numbers");

        Thread squares = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Square: " + (i * i));
                sleepSilently(80);
            }
        }, "Squares");

        numbers.start();
        squares.start();
        numbers.join();
        squares.join();
    }

    private static void sleepSilently(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}

