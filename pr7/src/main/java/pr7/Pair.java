package pr7;

// Пара может хранить значения двух разных типов
// A и B - независимые параметры типа, например String и Integer
public class Pair<A, B> {
    private final A first;
    private final B second;

    // Конструктор сохраняет оба значения в полях объекта
    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    // Фабричный метод создаёт пару без явного вызова конструктора
    // static позволяет вызвать Pair.of(...) без созданного заранее объекта
    public static <A, B> Pair<A, B> of(A first, B second) {
        return new Pair<>(first, second);
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }
}
