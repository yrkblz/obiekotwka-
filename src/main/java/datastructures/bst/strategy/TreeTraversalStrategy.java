package datastructures.bst.strategy;

import datastructures.MyList;
import datastructures.bst.BSTNode;

/**
 * Interfejs strategii trawersowania / przeszukiwania drzewa binarnego (Wzorzec Strategii - Strategy Pattern).
 * Zwraca własną listę MyList opartą na Node, bez wykorzystania java.util.*.
 *
 * @param <T> typ elementów w węzłach drzewa
 */
public interface TreeTraversalStrategy<T> {

    /**
     * Przechodzi przez drzewo rozpoczynając od podanego węzła głównego (root)
     * i zwraca własną listę MyList wartości węzłów w kolejności odwiedzin.
     *
     * @param root węzeł początkowy (korzeń drzewa)
     * @return własna lista elementów w kolejności ustalonej przez strategię
     */
    MyList<T> traverse(BSTNode<T> root);
}
