package pr11;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

public class Main {
    private static final int BALANCE_THREADS = 4;
    private static final int DEPOSITS_PER_THREAD = 50_000;
    private static final int RANGE_END = 80_000;
    private static final int SEGMENTS = 8;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("1. Потоки банка");
        printBankLines(System.out);

        System.out.println("\n2. Баланс в копейках");
        System.out.println("Эталон: 2000000");
        System.out.println("Без синхронизации: " + unsafeBalance());
        System.out.println("synchronized: " + synchronizedBalance());
        System.out.println("AtomicLong: " + atomicBalance());

        System.out.println("\n3. Количество чётных чисел от 1 до 80000");
        int sequential = countEven(1, RANGE_END);
        int parallel = countEvenInPool();
        System.out.println("Последовательно: " + sequential);
        System.out.println("В пуле: " + parallel);
        System.out.println("Результаты совпадают: " + (sequential == parallel));
    }

    static void printBankLines(PrintStream output) throws InterruptedException {
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            String label = "bank-" + (i + 1);
            threads[i] = new Thread(() -> {
                for (int line = 1; line <= 10; line++) {
                    output.println("[" + label + "] Строка " + line);
                }
            }, label);
        }
        startAndJoin(threads);
    }

    static long unsafeBalance() throws InterruptedException {
        Account account = new Account();
        runDeposits(account::depositUnsafe);
        return account.balance;
    }

    static long synchronizedBalance() throws InterruptedException {
        Account account = new Account();
        runDeposits(account::depositSynchronized);
        return account.balance;
    }

    static long atomicBalance() throws InterruptedException {
        AtomicLong balance = new AtomicLong();
        runDeposits(() -> balance.addAndGet(10));
        return balance.get();
    }

    private static void runDeposits(Runnable deposit) throws InterruptedException {
        Thread[] threads = new Thread[BALANCE_THREADS];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < DEPOSITS_PER_THREAD; j++) {
                    deposit.run();
                }
            });
        }
        startAndJoin(threads);
    }

    private static void startAndJoin(Thread[] threads) throws InterruptedException {
        // Сначала запускаем все потоки, затем ждём каждый из них
        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }

    static int countEven(int from, int to) {
        int count = 0;
        for (int number = from; number <= to; number++) {
            if (number % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    static int countEvenInPool() throws InterruptedException, ExecutionException {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Future<Integer>> futures = new ArrayList<>();
            int segmentSize = RANGE_END / SEGMENTS;

            // Сначала отправляем все сегменты, затем собираем результаты
            for (int i = 0; i < SEGMENTS; i++) {
                int from = i * segmentSize + 1;
                int to = (i + 1) * segmentSize;
                Callable<Integer> task = () -> countEven(from, to);
                futures.add(pool.submit(task));
            }

            int total = 0;
            for (Future<Integer> future : futures) {
                total += future.get();
            }
            return total;
        } finally {
            pool.shutdown();
        }
    }

    private static class Account {
        // Баланс хранится в копейках
        private long balance;

        void depositUnsafe() {
            // Два потока могут прочитать один баланс и потерять одно пополнение
            balance += 10;
        }

        synchronized void depositSynchronized() {
            balance += 10;
        }
    }
}
