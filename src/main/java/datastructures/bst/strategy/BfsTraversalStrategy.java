package datastructures.bst.strategy;

import datastructures.MyList;
import datastructures.Queue;
import datastructures.bst.BSTNode;

/**
 * Strategia przeszukiwania wszerz (Breadth-First Search / BFS / Level-Order)
 * zaimplementowana przy użyciu własnej kolejki opartej na Node ({@link Queue})
 * oraz zwracająca własną listę ({@link MyList}).
 * Całość bez użycia klas z java.util.*.
 *
 * @param <T> typ elementów w węzłach drzewa
 */
public class BfsTraversalStrategy<T> implements TreeTraversalStrategy<T> {

    @Override
    public MyList<T> traverse(BSTNode<T> root) {
        MyList<T> result = new MyList<>();
        if (root == null) {
            return result;
        }

        // Użycie własnej zaimplementowanej kolejki opartej na Node
        Queue<BSTNode<T>> queue = new Queue<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            BSTNode<T> current = queue.remove();
            result.add(current.getValue());

            // Kolejkowanie lewego potomka
            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            // Kolejkowanie prawego potomka
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }

        return result;
    }
}
