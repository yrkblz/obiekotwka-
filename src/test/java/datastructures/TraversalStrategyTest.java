package datastructures;

import datastructures.bst.BinarySearchTree;
import datastructures.bst.strategy.BfsTraversalStrategy;
import datastructures.bst.strategy.DfsInOrderTraversalStrategy;
import datastructures.bst.strategy.DfsOrder;
import datastructures.bst.strategy.DfsPostOrderTraversalStrategy;
import datastructures.bst.strategy.DfsPreOrderTraversalStrategy;
import datastructures.bst.strategy.DfsTraversalStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testy wzorca Strategii dla przeszukiwania drzewa BST (BFS i DFS z użyciem własnej Kolejki i Stosu na Node)")
class TraversalStrategyTest {

    private BinarySearchTree<Integer> bst;

    /*
     * Struktura testowego drzewa BST:
     *            50
     *          /    \
     *        25      75
     *       /  \    /  \
     *      10  35  60  90
     */
    @BeforeEach
    void setUp() {
        bst = new BinarySearchTree<>();
        bst.insertAll(50, 25, 75, 10, 35, 60, 90);
    }

    @Test
    @DisplayName("Strategia BFS (przeszukiwanie wszerz przy użyciu własnej Kolejki na Node) - kolejność poziomami")
    void testBfsTraversalStrategy() {
        BfsTraversalStrategy<Integer> bfsStrategy = new BfsTraversalStrategy<>();
        MyList<Integer> result = bfsStrategy.traverse(bst.getRoot());

        // Poziom 0: 50
        // Poziom 1: 25, 75
        // Poziom 2: 10, 35, 60, 90
        assertEquals(MyList.of(50, 25, 75, 10, 35, 60, 90), result);

        // Wygodna metoda bst.bfs()
        assertEquals(MyList.of(50, 25, 75, 10, 35, 60, 90), bst.bfs());
    }

    @Test
    @DisplayName("Strategia DFS Pre-Order (przeszukiwanie w głąb przy użyciu własnego Stosu na Node): Root -> Left -> Right")
    void testDfsPreOrderTraversalStrategy() {
        DfsPreOrderTraversalStrategy<Integer> dfsPreOrder = new DfsPreOrderTraversalStrategy<>();
        MyList<Integer> result = dfsPreOrder.traverse(bst.getRoot());

        assertEquals(MyList.of(50, 25, 10, 35, 75, 60, 90), result);

        // Wygodna metoda bst.dfs()
        assertEquals(MyList.of(50, 25, 10, 35, 75, 60, 90), bst.dfs());
    }

    @Test
    @DisplayName("Strategia DFS In-Order (przeszukiwanie w głąb przy użyciu własnego Stosu na Node): Left -> Root -> Right")
    void testDfsInOrderTraversalStrategy() {
        DfsInOrderTraversalStrategy<Integer> dfsInOrder = new DfsInOrderTraversalStrategy<>();
        MyList<Integer> result = dfsInOrder.traverse(bst.getRoot());

        // W drzewie BST In-Order zwraca elementy w porządku posortowanym rosnąco
        assertEquals(MyList.of(10, 25, 35, 50, 60, 75, 90), result);
        assertEquals(MyList.of(10, 25, 35, 50, 60, 75, 90), bst.inOrder());
    }

    @Test
    @DisplayName("Strategia DFS Post-Order (przeszukiwanie w głąb przy użyciu własnego Stosu na Node): Left -> Right -> Root")
    void testDfsPostOrderTraversalStrategy() {
        DfsPostOrderTraversalStrategy<Integer> dfsPostOrder = new DfsPostOrderTraversalStrategy<>();
        MyList<Integer> result = dfsPostOrder.traverse(bst.getRoot());

        assertEquals(MyList.of(10, 35, 25, 60, 90, 75, 50), result);
        assertEquals(MyList.of(10, 35, 25, 60, 90, 75, 50), bst.postOrder());
    }

    @Test
    @DisplayName("Uniwersalna klasa DfsTraversalStrategy z wyborem wariantu DfsOrder")
    void testDfsTraversalStrategyWithOptions() {
        DfsTraversalStrategy<Integer> defaultDfs = new DfsTraversalStrategy<>();
        assertEquals(DfsOrder.PRE_ORDER, defaultDfs.getOrder());
        assertEquals(MyList.of(50, 25, 10, 35, 75, 60, 90), defaultDfs.traverse(bst.getRoot()));

        DfsTraversalStrategy<Integer> inOrderDfs = new DfsTraversalStrategy<>(DfsOrder.IN_ORDER);
        assertEquals(MyList.of(10, 25, 35, 50, 60, 75, 90), inOrderDfs.traverse(bst.getRoot()));

        DfsTraversalStrategy<Integer> postOrderDfs = new DfsTraversalStrategy<>(DfsOrder.POST_ORDER);
        assertEquals(MyList.of(10, 35, 25, 60, 90, 75, 50), postOrderDfs.traverse(bst.getRoot()));

        // Wywołanie poprzez bst.dfs(DfsOrder)
        assertEquals(MyList.of(10, 25, 35, 50, 60, 75, 90), bst.dfs(DfsOrder.IN_ORDER));
    }

    @Test
    @DisplayName("Wzorzec Strategii: dynamiczna zmiana strategii przeszukiwania w klasie BST w trakcie działania programu")
    void testStrategyPatternDynamicSwitching() {
        // Domyślnie drzewo ma ustawioną strategię BFS
        assertInstanceOf(BfsTraversalStrategy.class, bst.getTraversalStrategy());
        assertEquals(MyList.of(50, 25, 75, 10, 35, 60, 90), bst.traverse());

        // Dynamiczna zmiana na DFS Pre-Order
        bst.setTraversalStrategy(new DfsPreOrderTraversalStrategy<>());
        assertInstanceOf(DfsPreOrderTraversalStrategy.class, bst.getTraversalStrategy());
        assertEquals(MyList.of(50, 25, 10, 35, 75, 60, 90), bst.traverse());

        // Dynamiczna zmiana na DFS In-Order
        bst.setTraversalStrategy(new DfsInOrderTraversalStrategy<>());
        assertEquals(MyList.of(10, 25, 35, 50, 60, 75, 90), bst.traverse());

        // Dynamiczna zmiana na DFS Post-Order
        bst.setTraversalStrategy(new DfsPostOrderTraversalStrategy<>());
        assertEquals(MyList.of(10, 35, 25, 60, 90, 75, 50), bst.traverse());

        // Zmiana z powrotem na BFS
        bst.setTraversalStrategy(new BfsTraversalStrategy<>());
        assertEquals(MyList.of(50, 25, 75, 10, 35, 60, 90), bst.traverse());
    }

    @Test
    @DisplayName("Wzorzec Strategii: wywołanie traverse z przekazaniem strategii ad-hoc bez zmiany domyślnej strategii")
    void testTraverseWithAdHocStrategy() {
        bst.setTraversalStrategy(new BfsTraversalStrategy<>());

        // Przekazanie DFS in-order bezpośrednio
        MyList<Integer> inOrderResult = bst.traverse(new DfsInOrderTraversalStrategy<>());
        assertEquals(MyList.of(10, 25, 35, 50, 60, 75, 90), inOrderResult);

        // Domyślna strategia w drzewie nie uległa zmianie i nadal jest to BFS
        assertInstanceOf(BfsTraversalStrategy.class, bst.getTraversalStrategy());
        assertEquals(MyList.of(50, 25, 75, 10, 35, 60, 90), bst.traverse());
    }

    @Test
    @DisplayName("Ustawienie strategii na null powinno zgłosić IllegalArgumentException")
    void testNullStrategyThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> bst.setTraversalStrategy(null));
        assertThrows(IllegalArgumentException.class, () -> bst.traverse(null));
    }

    @Test
    @DisplayName("Wszystkie strategie poprawnie obsługują puste drzewo (zwracają pustą listę MyList)")
    void testAllStrategiesOnEmptyTree() {
        BinarySearchTree<Integer> emptyTree = new BinarySearchTree<>();

        assertTrue(new BfsTraversalStrategy<Integer>().traverse(emptyTree.getRoot()).isEmpty());
        assertTrue(new DfsPreOrderTraversalStrategy<Integer>().traverse(emptyTree.getRoot()).isEmpty());
        assertTrue(new DfsInOrderTraversalStrategy<Integer>().traverse(emptyTree.getRoot()).isEmpty());
        assertTrue(new DfsPostOrderTraversalStrategy<Integer>().traverse(emptyTree.getRoot()).isEmpty());
    }

    @Test
    @DisplayName("Wszystkie strategie poprawnie obsługują drzewo z pojedynczym węzłem")
    void testAllStrategiesOnSingleNodeTree() {
        BinarySearchTree<String> singleNodeTree = new BinarySearchTree<>();
        singleNodeTree.insert("Root");

        assertEquals(MyList.of("Root"), new BfsTraversalStrategy<String>().traverse(singleNodeTree.getRoot()));
        assertEquals(MyList.of("Root"), new DfsPreOrderTraversalStrategy<String>().traverse(singleNodeTree.getRoot()));
        assertEquals(MyList.of("Root"), new DfsInOrderTraversalStrategy<String>().traverse(singleNodeTree.getRoot()));
        assertEquals(MyList.of("Root"), new DfsPostOrderTraversalStrategy<String>().traverse(singleNodeTree.getRoot()));
    }
}
