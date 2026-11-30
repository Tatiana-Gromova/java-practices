package pr11;

import java.util.concurrent.atomic.AtomicLong;

class BankBalance {
    static final long EXPECTED_BALANCE = 2_000_000L;
    private static final int THREAD_COUNT = 4;
    private static final int DEPOSITS_PER_THREAD = 50_000;

    static long unsafeBalance() throws InterruptedException {
        BankBalance account = new BankBalance();
        runDeposits(account::depositUnsafe);
        return account.balance;
    }

    static long synchronizedBalance() throws InterruptedException {
        BankBalance account = new BankBalance();
        runDeposits(account::depositSynchronized);
        return account.balance;
    }

    static long atomicBalance() throws InterruptedException {
        // AtomicLong выполняет прибавление целиком и хранит значение типа long
        AtomicLong balance = new AtomicLong();
        runDeposits(() -> balance.addAndGet(10));
        return balance.get();
    }

    // Баланс хранится в копейках
    private long balance;

    private void depositUnsafe() {
        // Два потока могут прочитать один баланс и потерять одно пополнение
        balance += 10;
    }

    private synchronized void depositSynchronized() {
        // Блокировка счёта пропускает в этот метод только один поток за раз
        balance += 10;
    }

    private static void runDeposits(Runnable deposit) throws InterruptedException {
        Thread[] threads = new Thread[THREAD_COUNT];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                // Каждый поток выполняет 50 000 пополнений общего счёта
                for (int j = 0; j < DEPOSITS_PER_THREAD; j++) {
                    deposit.run();
                }
            });
            threads[i].start();
        }

        // Читаем итоговый баланс после завершения всех пополнений
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
