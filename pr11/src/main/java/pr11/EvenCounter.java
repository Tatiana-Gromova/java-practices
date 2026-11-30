package pr11;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class EvenCounter {
    private static final int POOL_SIZE = 4;
    private static final int RANGE_END = 80_000;
    private static final int SEGMENTS = 8;

    static int countEvenSequentially() {
        return countEven(1, RANGE_END);
    }

    static int countEvenInPool() throws InterruptedException, ExecutionException {
        ExecutorService pool = Executors.newFixedThreadPool(POOL_SIZE);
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

    private static int countEven(int from, int to) {
        int count = 0;
        for (int number = from; number <= to; number++) {
            if (number % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
