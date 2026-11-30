package pr11;

import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Задание 1 — печатаем строки банка из трёх потоков
        BankPrinter.printLines(System.out);

        // Задание 2 — сравниваем три способа пополнения с эталоном
        System.out.println("bank#main#1 Эталонный баланс: " + BankBalance.EXPECTED_BALANCE);
        System.out.println("bank#main#2 Без синхронизации: " + BankBalance.unsafeBalance());
        System.out.println("bank#main#3 synchronized: " + BankBalance.synchronizedBalance());
        System.out.println("bank#main#4 AtomicLong: " + BankBalance.atomicBalance());

        // Задание 3 — сверяем результат пула с последовательным подсчётом
        int sequential = EvenCounter.countEvenSequentially();
        int parallel = EvenCounter.countEvenInPool();
        System.out.println("bank#main#5 Чётных последовательно: " + sequential);
        System.out.println("bank#main#6 Чётных в пуле: " + parallel);
        System.out.println("bank#main#7 Результаты совпадают: " + (sequential == parallel));
    }
}
