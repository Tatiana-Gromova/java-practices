package pr7;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GenericUtilsTest {
    @Test
    // Один и тот же метод подсчёта работает со строками.
    void countsStrings() {
        assertEquals(2, GenericUtils.countOccurrences(
                List.of("Письмо", "Посылка", "Письмо"), "Письмо"));
    }

    @Test
    // Проверяем работу метода подсчёта с числами.
    void countsIntegers() {
        assertEquals(2, GenericUtils.countOccurrences(List.of(2, 3, 2), 2));
    }

    @Test
    // Если совпадений нет, результат должен быть равен нулю.
    void returnsZeroWhenAbsent() {
        assertEquals(0, GenericUtils.countOccurrences(List.of("Письмо"), "Посылка"));
    }

    @Test
    // По правилу PECS копируем Integer в коллекцию Number.
    void copiesWithPecs() {
        List<Integer> source = List.of(1, 2);
        List<Number> target = new ArrayList<>();
        GenericUtils.copy(source, target);
        assertEquals(List.of(1, 2), target);
    }
}
