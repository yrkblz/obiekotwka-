package datastructures.bst.strategy;

/**
 * Typ wyliczeniowy określający wariant przeszukiwania w głąb (DFS).
 */
public enum DfsOrder {
    /**
     * Wzdłużny (Root, Left, Right) - klasyczny DFS.
     */
    PRE_ORDER,

    /**
     * Poprzeczny (Left, Root, Right) - w BST daje elementy w porządku posortowanym.
     */
    IN_ORDER,

    /**
     * Wsteczny (Left, Right, Root).
     */
    POST_ORDER
}
