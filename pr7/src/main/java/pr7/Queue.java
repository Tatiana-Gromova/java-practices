package pr7;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
// <? extends ...>
// Обобщённая очередь для почтовых отправлений
// T обозначает тип элементов: String, Integer и другие
public class Queue<T> {
    // ArrayDeque хранит элементы; final запрещает замену ссылки, но не изменение очереди
    private final ArrayDeque<T> items = new ArrayDeque<>();

    // Добавляем элемент в конец очереди
    public void enqueue(T item) {
        items.addLast(item); // Добавление в конец - часть правила FIFO
    }

    // Забираем первый элемент. Пустая очередь вызывает unchecked-исключение
    public T dequeue() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return items.removeFirst(); // Удаляем самый первый добавленный элемент
    }

    // Проверяем, есть ли элементы
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Узнаём количество элементов
    public int size() {
        return items.size();
    }
}
