package pr7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class QueueTest {
    @Test
    // Проверяем FIFO: первый добавленный элемент извлекается первым.
    void removesInInsertionOrder() {
        Queue<String> queue = new Queue<>();
        queue.enqueue("Письмо");
        queue.enqueue("Посылка");
        assertEquals("Письмо", queue.dequeue());
        assertEquals("Посылка", queue.dequeue());
    }

    @Test
    // Проверяем использование очереди с другим типом данных.
    void worksWithInteger() {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(10);
        assertEquals(10, queue.dequeue());
    }

    @Test
    // Проверяем размер и признак пустой очереди.
    void checksSizeAndEmpty() {
        Queue<String> queue = new Queue<>();
        assertTrue(queue.isEmpty());
        queue.enqueue("Письмо");
        assertEquals(1, queue.size());
        assertFalse(queue.isEmpty());
    }

    @Test
    // assertThrows ожидает исключение при попытке получить элемент из пустой очереди.
    void throwsOnEmptyQueue() {
        Queue<String> queue = new Queue<>();
        assertThrows(NoSuchElementException.class, queue::dequeue);
    }
}
