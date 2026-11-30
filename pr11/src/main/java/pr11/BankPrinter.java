package pr11;

import java.io.PrintStream;

class BankPrinter {
    private static final int THREAD_COUNT = 3;
    private static final int LINES_PER_THREAD = 10;

    static void printLines(PrintStream output) throws InterruptedException {
        Thread[] threads = new Thread[THREAD_COUNT];
        for (int i = 0; i < threads.length; i++) {
            String threadName = "printer-" + i;
            threads[i] = new Thread(() -> {
                for (int line = 1; line <= LINES_PER_THREAD; line++) {
                    // Метка содержит тему, имя потока и номер строки
                    output.println("bank#" + threadName + "#" + line);
                }
            }, threadName);
            // Запускаем поток сразу, поэтому строки разных потоков могут чередоваться
            threads[i].start();
        }

        // Ждём завершения всех потоков печати
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
