package datastructures;

/**
 * Generyczna implementacja stosu (LIFO) oparta na węzłach (Node),
 * dokładnie według schematu i rysunków z tablicy:
 *
 * Stos = top
 * 1. top -> [val: 1, next: null]
 * 2. top -> [val: 2, next: 1]
 *    newNode.next = top
 *    top = newNode
 * Usuwanie (pop/remove):
 *    top = top.next
 *    size--;
 *
 * Wszystko zrealizowane bez użycia bibliotek java.util.*.
 *
 * @param <T> generyczny typ danych
 */
public class Stack<T> extends AbstractDataStruct<T> {

    protected Node<T> top;

    /**
     * Tworzy pusty stos (top = null, size = 0).
     */
    public Stack() {
        super();
        this.top = null;
    }

    /**
     * Wersja 1: Dodawanie pojedynczego elementu na wierzchołek stosu (add(T val)).
     * Zgodne z tablicą:
     * newNode.next = top;
     * top = newNode;
     *
     * @param val wartość do dodania
     */
    @Override
    public void add(T val) {
        Node<T> newNode = new Node<>(val, top);
        top = newNode;
        size++;
    }

    /**
     * Wersja 2: Dodawanie kolejnego stosu tego samego typu (add(Stack other)).
     * Umieszcza elementy przekazanego stosu na wierzchu bieżącego stosu,
     * zachowując ich relatywną kolejność (wierzchołek dodawanego stosu staje się nowym wierzchołkiem).
     * Wykorzystuje własny stos pomocniczy do odwrócenia kolejności – bez java.util.*!
     *
     * @param otherStack stos, którego elementy dodajemy
     * @throws IllegalArgumentException jeśli otherStack jest null
     */
    public void add(Stack<T> otherStack) {
        if (otherStack == null) {
            throw new IllegalArgumentException("Stos nie może być null");
        }
        // Pomocniczy stos do zachowania właściwego ułożenia na szczycie
        Stack<T> temp = new Stack<>();
        Node<T> current = otherStack.top;
        int count = otherStack.size;
        for (int i = 0; i < count && current != null; i++) {
            temp.add(current.value);
            current = current.next;
        }
        while (!temp.isEmpty()) {
            this.add(temp.remove());
        }
    }

    /**
     * Dodawanie elementów z dowolnej struktury dziedziczącej po AbstractDataStruct.
     *
     * @param other struktura danych
     * @throws IllegalArgumentException jeśli other jest null
     */
    @Override
    public void add(AbstractDataStruct<T> other) {
        if (other == null) {
            throw new IllegalArgumentException("Struktura nie może być null");
        }
        if (other instanceof Stack<T> otherStack) {
            add(otherStack);
        } else {
            MyList<T> list = other.toList();
            for (int i = list.size() - 1; i >= 0; i--) {
                this.add(list.get(i));
            }
        }
    }

    /**
     * Pobiera i usuwa element z wierzchołka stosu (LIFO).
     * Zgodne z tablicą:
     * top = top.next;
     * size--;
     *
     * @return usunięty element
     * @throws RuntimeException jeśli stos jest pusty
     */
    @Override
    public T remove() {
        if (isEmpty()) {
            throw new RuntimeException("Stos jest pusty");
        }
        T val = top.value;
        top = top.next;
        size--;
        return val;
    }

    /**
     * Aliasy operacji stosu zgodne z tablicą:
     * - push -> add
     * - pop  -> remove
     */
    public void push(T val) {
        add(val);
    }

    public void push(Stack<T> otherStack) {
        add(otherStack);
    }

    public T pop() {
        return remove();
    }

    public T poll() {
        return remove();
    }

    /**
     * Zwraca element z wierzchołka stosu bez usuwania go.
     *
     * @return element z wierzchołka
     * @throws RuntimeException jeśli stos jest pusty
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stos jest pusty");
        }
        return top.value;
    }

    /**
     * Czyści stos.
     */
    @Override
    public void clear() {
        top = null;
        size = 0;
    }

    /**
     * Sprawdza, czy stos zawiera podaną wartość (przechodzenie po węzłach Node).
     *
     * @param val szukana wartość
     * @return true jeśli znaleziono, false w przeciwnym razie
     */
    @Override
    public boolean contains(T val) {
        Node<T> current = top;
        while (current != null) {
            if (val == null ? current.value == null : val.equals(current.value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Zwraca elementy stosu jako własną listę MyList od wierzchołka do dołu.
     *
     * @return lista elementów
     */
    @Override
    public MyList<T> toList() {
        MyList<T> list = new MyList<>();
        Node<T> current = top;
        while (current != null) {
            list.add(current.value);
            current = current.next;
        }
        return list;
    }

    public Node<T> getTop() {
        return top;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Stack[top -> ");
        Node<T> current = top;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
