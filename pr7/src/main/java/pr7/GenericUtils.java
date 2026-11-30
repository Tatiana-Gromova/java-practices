package pr7;

import java.util.List;
import java.util.Objects;

// Обобщённые методы для работы со списками
public final class GenericUtils {
    private GenericUtils() {
        // У служебного класса не создаём объекты
    }

    // Считаем, сколько раз значение встречается в списке
    // <T> делает метод универсальным для списков строк, чисел и других объектов
    public static <T> int countOccurrences(List<T> list, T value) {
        int count = 0;
        for (T item : list) {
            // Objects.equals сравнивает значения и корректно работает с null
            if (Objects.equals(item, value)) {
                count++;
            }
        }
        return count;
    }

    // PECS: читаем T из source (extends), записываем T в target (super)
    // PECS: extends - источник (читаем), super - получатель (добавляем)
    public static <T> void copy(List<? extends T> source, List<? super T> target) {
        for (T item : source) {
            target.add(item);
        }
    }
}
