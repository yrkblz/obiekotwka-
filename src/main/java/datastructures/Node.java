package datastructures;

/**
 * Generyczna klasa węzła (Node) dla struktur wiązanych,
 * zgodna ze schematem z wykładu/tablicy:
 * Node {
 *     T value;
 *     Node next;
 * }
 *
 * @param <T> typ wartości przechowywanej w węźle
 */
public class Node<T> {

    public T value;
    public Node<T> next;

    /**
     * Konstruktor jednoargumentowy zgodny ze schematem z tablicy:
     * Node(T value) { this.value = value; }
     *
     * @param value wartość przechowywana w węźle
     */
    public Node(T value) {
        this.value = value;
        this.next = null;
    }

    /**
     * Konstruktor dwuargumentowy ustawiający wartość oraz referencję do kolejnego węzła.
     *
     * @param value wartość węzła
     * @param next  kolejny węzeł
     */
    public Node(T value, Node<T> next) {
        this.value = value;
        this.next = next;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
