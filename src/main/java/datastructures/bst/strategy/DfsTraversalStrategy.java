package datastructures.bst.strategy;

import datastructures.MyList;
import datastructures.bst.BSTNode;

/**
 * Uniwersalna strategia przeszukiwania w głąb (DFS), która domyślnie
 * realizuje przejście pre-order, z możliwością wyboru innego wariantu (in-order, post-order).
 * Wszystkie warianty bazują na własnej implementacji stosu ({@link datastructures.Stack})
 * i liście {@link MyList}, bez java.util.*.
 *
 * @param <T> typ elementów w węzłach drzewa
 */
public class DfsTraversalStrategy<T> implements TreeTraversalStrategy<T> {

    private final DfsOrder order;
    private final TreeTraversalStrategy<T> delegate;

    /**
     * Domyślny konstruktor realizujący klasyczne przeszukiwanie DFS (Pre-Order).
     */
    public DfsTraversalStrategy() {
        this(DfsOrder.PRE_ORDER);
    }

    /**
     * Konstruktor pozwalający określić wariant DFS.
     *
     * @param order wariant porządku DFS
     */
    public DfsTraversalStrategy(DfsOrder order) {
        this.order = (order != null) ? order : DfsOrder.PRE_ORDER;
        this.delegate = switch (this.order) {
            case IN_ORDER -> new DfsInOrderTraversalStrategy<>();
            case POST_ORDER -> new DfsPostOrderTraversalStrategy<>();
            case PRE_ORDER -> new DfsPreOrderTraversalStrategy<>();
        };
    }

    public DfsOrder getOrder() {
        return order;
    }

    @Override
    public MyList<T> traverse(BSTNode<T> root) {
        return delegate.traverse(root);
    }
}
