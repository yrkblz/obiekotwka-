package datastructures;

/**
 * Generyczna implementacja kolejki (FIFO) oparta na węzłach (Node),
 * dokładnie według schematu i rysunków z tablicy:
 *
 * Kolejka = head i tail
 * 1. head = tail = New Node
 * 2. tail.next = New Node
 *    tail = New Node
 * Usuwanie:
 *    head = head.next
 *    size--;
 *
 * Wszystko zrealizowane bez użycia bibliotek java.util.*.
 *
 * @param <T> generyczny typ danych
 */
public class Queue<T> extends AbstractDataStruct<T> {

    protected Node<T> head;
    protected Node<T> tail;

    /**
     * Tworzy pustą kolejkę (head = null, tail = null, size = 0).
     */
    public Queue() {
        super();
        this.head = null;
        this.tail = null;
    }

    /**
     * Wersja 1: Dodawanie pojedynczego elementu na koniec kolejki (add(T val)).
     * Zgodne z tablicą:
     * 1. head = tail = New Node (gdy pusta)
     * 2. tail.next = New Node; tail = New Node;
     *
     * @param val wartość do dodania
     */
    @Override
    public void add(T val) {
        Node<T> newNode = new Node<>(val);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Wersja 2: Dodawanie kolejnej kolejki tego samego typu (add(Queue other)).
     * Przechodzi po węzłach (Node) przekazanej kolejki i dodaje elementy na koniec bieżącej.
     * Struktura źródłowa pozostaje nienaruszona.
     *
     * @param otherQueue kolejka, której elementy dodajemy
     * @throws IllegalArgumentException jeśli otherQueue jest null
     */
    public void add(Queue<T> otherQueue) {
        if (otherQueue == null) {
            throw new IllegalArgumentException("Kolejka nie może być null");
        }
        // Pobieramy rozmiar źródła, aby bezpiecznie obsłużyć dodanie kolejki do samej siebie
        int count = otherQueue.size;
        Node<T> current = otherQueue.head;
        for (int i = 0; i < count && current != null; i++) {
            this.add(current.value);
            current = current.next;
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
        if (other instanceof Queue<T> otherQueue) {
            add(otherQueue);
        } else {
            MyList<T> list = other.toList();
            for (int i = 0; i < list.size(); i++) {
                this.add(list.get(i));
            }
        }
    }

    /**
     * Pobiera i usuwa element z początku kolejki (FIFO).
     * Zgodne z tablicą:
     * head = head.next
     * size--;
     *
     * @return usunięty element
     * @throws RuntimeException jeśli kolejka jest pusta
     */
    @Override
    public T remove() {
        if (isEmpty()) {
            throw new RuntimeException("Kolejka jest pusta");
        }
        T val = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return val;
    }

    /**
     * Aliasy operacji kolejki zgodne z tablicą:
     * - enqueue -> add
     * - dequeue -> remove
     */
    public void enqueue(T val) {
        add(val);
    }

    public void enqueue(Queue<T> otherQueue) {
        add(otherQueue);
    }

    public T dequeue() {
        return remove();
    }

    public T poll() {
        return remove();
    }

    /**
     * Zwraca element z początku kolejki bez usuwania go.
     *
     * @return element z początku kolejki
     * @throws RuntimeException jeśli kolejka jest pusta
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Kolejka jest pusta");
        }
        return head.value;
    }

    /**
     * Czyści kolejkę.
     */
    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Sprawdza, czy kolejka zawiera wskazany element (przechodzenie po węzłach Node).
     *
     * @param val szukana wartość
     * @return true jeśli znaleziono, false w przeciwnym razie
     */
    @Override
    public boolean contains(T val) {
        Node<T> current = head;
        while (current != null) {
            if (val == null ? current.value == null : val.equals(current.value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Zwraca elementy kolejki jako własną listę MyList opartą na Node.
     *
     * @return lista elementów w kolejności FIFO
     */
    @Override
    public MyList<T> toList() {
        MyList<T> list = new MyList<>();
        Node<T> current = head;
        while (current != null) {
            list.add(current.value);
            current = current.next;
        }
        return list;
    }

    public Node<T> getHead() {
        return head;
    }

    public Node<T> getTail() {
        return tail;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Queue[");
        Node<T> current = head;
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
