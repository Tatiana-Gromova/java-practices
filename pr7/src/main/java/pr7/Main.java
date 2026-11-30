package pr7;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        //Очередь строк: почтовые отправления обрабатываются по порядку
        Queue<String> mail = new Queue<>();
        mail.enqueue("Письмо №1");
        mail.enqueue("Посылка №2");
        mail.enqueue("Письмо №3");

        System.out.println("Очередь почты:");
        //Пока очередь не пуста, извлекаем элементы по принципу FIFO.
        while (!mail.isEmpty()) {
            System.out.println("Выдано: " + mail.dequeue());
        }

        // Демонстрируем обработку пустой очереди.
        try {
            mail.dequeue();
        } catch (NoSuchElementException e) { // Перехватываем ошибку пустой очереди.
            System.out.println("Ошибка: " + e.getMessage());
        }

        //Второй тип-параметр: очередь числовых идентификаторов
        //обобщённый класс работает не только со String, но и с Integer.
        Queue<Integer> numbers = new Queue<>();
        numbers.enqueue(101);
        numbers.enqueue(102);
        System.out.println("Первый номер: " + numbers.dequeue());

        // Обобщённый метод считает вхождения элемента в список.
        List<String> letters = List.of("Письмо", "Посылка", "Письмо");
        System.out.println("Слово «Письмо» встречается: "
                + GenericUtils.countOccurrences(letters, "Письмо"));
        List<Integer> codes = List.of(10, 20, 10, 30);
        System.out.println("Число 10 встречается: "
                + GenericUtils.countOccurrences(codes, 10));

        // Pair<A, B> хранит данные двух разных типов.
        // Фабричный метод of сам определяет типы пары по аргументам.
        Pair<String, Integer> parcel = Pair.of("Посылка №2", 250);
        System.out.println("Пара: " + parcel.getFirst() + ", вес "
                + parcel.getSecond() + " г");

        // PECS: копируем Integer из источника в список Number.
        List<Integer> source = List.of(1, 2, 3);
        List<Number> target = new ArrayList<>();
        GenericUtils.copy(source, target);
        System.out.println("Скопированные числа: " + target);
    }
}
