package pr7;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PairTest {
    @Test
    // Проверяем метод Pair.of() и геттеры значений разных типов.
    void storesTwoDifferentTypes() {
        Pair<String, Integer> pair = Pair.of("Посылка", 250);
        assertEquals("Посылка", pair.getFirst());
        assertEquals(250, pair.getSecond());
    }
}
