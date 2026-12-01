package datastructures.bst.strategy;

import datastructures.MyList;
import datastructures.Stack;
import datastructures.bst.BSTNode;

/**
 * Strategia przeszukiwania w głąb w porządku in-order (Left, Root, Right)
 * zaimplementowana przy użyciu własnego stosu opartego na Node ({@link Stack}).
 * W drzewie BST zwraca elementy posortowane rosnąco.
 * Całość bez użycia klas z java.util.*.
 *
 * @param <T> typ elementów w węzłach drzewa
 */
public class DfsInOrderTraversalStrategy<T> implements TreeTraversalStrategy<T> {

    @Override
    public MyList<T> traverse(BSTNode<T> root) {
        MyList<T> result = new MyList<>();
        Stack<BSTNode<T>> stack = new Stack<>();
        BSTNode<T> current = root;

        while (current != null || !stack.isEmpty()) {
            // Przejście maksymalnie w lewo, odkładając węzły na własny stos
            while (current != null) {
                stack.add(current);
                current = current.getLeft();
            }

            current = stack.remove();
            result.add(current.getValue());

            // Przejście do prawego poddrzewa
            current = current.getRight();
        }

        return result;
    }
}
