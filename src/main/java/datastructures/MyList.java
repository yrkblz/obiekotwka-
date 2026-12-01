package datastructures;

/**
 * Własna generyczna implementacja listy opartej na węzłach (Node-based linked list),
 * stworzona w 100% od podstaw bez użycia bibliotek java.util.*.
 *
 * @param <T> typ elementów w liście
 */
public class MyList<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Tworzy nową pustą listę.
     */
    public MyList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Dodaje element na koniec listy.
     *
     * @param value wartość do dodania
     */
    public void add(T value) {
        Node<T> newNode = new Node<>(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Pobiera element o wskazanym indeksie.
     *
     * @param index indeks elementu (od 0 do size - 1)
     * @return wartość elementu
     * @throws IndexOutOfBoundsException jeśli indeks jest poza zakresem
     */
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Indeks poza zakresem: " + index + ", rozmiar: " + size);
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }

    /**
     * Zwraca liczbę elementów w liście.
     *
     * @return rozmiar listy
     */
    public int size() {
        return size;
    }

    /**
     * Sprawdza, czy lista jest pusta.
     *
     * @return true jeśli pusta, false w przeciwnym razie
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Sprawdza, czy lista zawiera podany element.
     *
     * @param value szukany element
     * @return true jeśli znaleziono, false w przeciwnym razie
     */
    public boolean contains(T value) {
        Node<T> current = head;
        while (current != null) {
            if (value == null ? current.value == null : value.equals(current.value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Czyści listę.
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Zwraca referencję do pierwszego węzła listy.
     *
     * @return głowa listy
     */
    public Node<T> getHead() {
        return head;
    }

    /**
     * Metoda fabryczna tworząca listę z podanych elementów.
     *
     * @param <E> typ elementów
     * @param elements elementy
     * @return nowa lista zawierająca przekazane elementy
     */
    @SafeVarargs
    public static <E> MyList<E> of(E... elements) {
        MyList<E> list = new MyList<>();
        if (elements != null) {
            for (E elem : elements) {
                list.add(elem);
            }
        }
        return list;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyList<?> other)) return false;
        if (this.size != other.size()) return false;

        Node<T> c1 = this.head;
        for (int i = 0; i < other.size(); i++) {
            Object v2 = other.get(i);
            if (c1.value == null ? v2 != null : !c1.value.equals(v2)) {
                return false;
            }
            c1 = c1.next;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 1;
        Node<T> current = head;
        while (current != null) {
            hash = 31 * hash + (current.value == null ? 0 : current.value.hashCode());
            current = current.next;
        }
        return hash;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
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
