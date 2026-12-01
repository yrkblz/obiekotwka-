package datastructures.bst.strategy;

import datastructures.MyList;
import datastructures.Stack;
import datastructures.bst.BSTNode;

/**
 * Strategia przeszukiwania w głąb w porządku post-order (Left, Right, Root)
 * zaimplementowana przy użyciu dwóch własnych stosów opartych na Node ({@link Stack}).
 * Całość bez użycia klas z java.util.*.
 *
 * @param <T> typ elementów w węzłach drzewa
 */
public class DfsPostOrderTraversalStrategy<T> implements TreeTraversalStrategy<T> {

    @Override
    public MyList<T> traverse(BSTNode<T> root) {
        MyList<T> result = new MyList<>();
        if (root == null) {
            return result;
        }

        Stack<BSTNode<T>> s1 = new Stack<>();
        Stack<BSTNode<T>> s2 = new Stack<>();

        s1.add(root);
        while (!s1.isEmpty()) {
            BSTNode<T> node = s1.remove();
            s2.add(node);

            if (node.getLeft() != null) {
                s1.add(node.getLeft());
            }
            if (node.getRight() != null) {
                s1.add(node.getRight());
            }
        }

        while (!s2.isEmpty()) {
            result.add(s2.remove().getValue());
        }

        return result;
    }
}
