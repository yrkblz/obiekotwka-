package datastructures.bst;

/**
 * Węzeł binarnego drzewa poszukiwań (BST).
 *
 * @param <T> typ wartości przechowywanej w węźle
 */
public class BSTNode<T> {

    public T value;
    public BSTNode<T> left;
    public BSTNode<T> right;

    /**
     * Tworzy nowy węzeł o podanej wartości bez potomków.
     *
     * @param value wartość przechowywana w węźle
     */
    public BSTNode(T value) {
        this(value, null, null);
    }

    /**
     * Tworzy nowy węzeł o podanej wartości ze wskazanymi potomkami.
     *
     * @param value wartość przechowywana w węźle
     * @param left  lewy potomek
     * @param right prawy potomek
     */
    public BSTNode(T value, BSTNode<T> left, BSTNode<T> right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public BSTNode<T> getLeft() {
        return left;
    }

    public void setLeft(BSTNode<T> left) {
        this.left = left;
    }

    public BSTNode<T> getRight() {
        return right;
    }

    public void setRight(BSTNode<T> right) {
        this.right = right;
    }

    /**
     * Sprawdza, czy węzeł jest liściem (nie ma dzieci).
     *
     * @return true jeśli węzeł jest liściem, false w przeciwnym razie
     */
    public boolean isLeaf() {
        return left == null && right == null;
    }

    @Override
    public String toString() {
        return "BSTNode(" + value + ")";
    }
}
