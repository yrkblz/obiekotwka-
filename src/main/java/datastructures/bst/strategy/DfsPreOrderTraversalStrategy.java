package datastructures.bst.strategy;

import datastructures.MyList;
import datastructures.Stack;
import datastructures.bst.BSTNode;

/**
 * Strategia przeszukiwania w głąb w porządku pre-order (Root, Left, Right)
 * zaimplementowana przy użyciu własnego stosu opartego na Node ({@link Stack})
 * oraz zwracająca własną listę ({@link MyList}).
 * Całość bez użycia klas z java.util.*.
 *
 * @param <T> typ elementów w węzłach drzewa
 */
public class DfsPreOrderTraversalStrategy<T> implements TreeTraversalStrategy<T> {

    @Override
    public MyList<T> traverse(BSTNode<T> root) {
        MyList<T> result = new MyList<>();
        if (root == null) {
            return result;
        }

        // Użycie własnego zaimplementowanego stosu opartego na Node
        Stack<BSTNode<T>> stack = new Stack<>();
        stack.add(root);

        while (!stack.isEmpty()) {
            BSTNode<T> current = stack.remove();
            result.add(current.getValue());

            // Na stos najpierw wrzucamy prawe dziecko, a potem lewe,
            // aby lewe dziecko zostało zdjęte jako pierwsze (Pre-Order)
            if (current.getRight() != null) {
                stack.add(current.getRight());
            }
            if (current.getLeft() != null) {
                stack.add(current.getLeft());
            }
        }

        return result;
    }
}
