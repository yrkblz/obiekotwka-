package datastructures.bst;

import datastructures.MyList;
import datastructures.bst.strategy.BfsTraversalStrategy;
import datastructures.bst.strategy.DfsInOrderTraversalStrategy;
import datastructures.bst.strategy.DfsOrder;
import datastructures.bst.strategy.DfsPostOrderTraversalStrategy;
import datastructures.bst.strategy.DfsPreOrderTraversalStrategy;
import datastructures.bst.strategy.DfsTraversalStrategy;
import datastructures.bst.strategy.TreeTraversalStrategy;

/**
 * Generyczna implementacja binarnego drzewa poszukiwań (Binary Search Tree - BST).
 * Przeszukiwanie w drzewie bazuje na wzorcu strategii (Strategy Pattern), umożliwiając
 * wykonywanie przeszukiwania wszerz (BFS) oraz w głąb (DFS) z wykorzystaniem
 * wyłącznie własnych struktur danych (kolejki i stosu opartych na Node).
 * Całkowity brak zależności od pakietu java.util.*.
 *
 * @param <T> typ przechowywanych elementów, musi implementować {@link Comparable}
 */
public class BinarySearchTree<T extends Comparable<T>> {

    private BSTNode<T> root;
    private int size;
    private TreeTraversalStrategy<T> traversalStrategy;

    /**
     * Domyślny konstruktor tworzący puste drzewo BST
     * z domyślną strategią przeszukiwania wszerz (BFS).
     */
    public BinarySearchTree() {
        this(new BfsTraversalStrategy<>());
    }

    /**
     * Konstruktor tworzący puste drzewo BST z określoną strategią przeszukiwania.
     *
     * @param traversalStrategy początkowa strategia przeszukiwania drzewa
     */
    public BinarySearchTree(TreeTraversalStrategy<T> traversalStrategy) {
        this.root = null;
        this.size = 0;
        setTraversalStrategy(traversalStrategy);
    }

    // ==========================================
    // METODY WZORCA STRATEGII (Strategy Pattern)
    // ==========================================

    /**
     * Ustawia bieżącą strategię przeszukiwania drzewa (wzorzec Strategii).
     *
     * @param traversalStrategy nowa strategia przeszukiwania
     * @throws IllegalArgumentException jeśli strategia jest null
     */
    public void setTraversalStrategy(TreeTraversalStrategy<T> traversalStrategy) {
        if (traversalStrategy == null) {
            throw new IllegalArgumentException("Strategia przeszukiwania nie może być null");
        }
        this.traversalStrategy = traversalStrategy;
    }

    /**
     * Zwraca aktualnie ustawioną strategię przeszukiwania.
     *
     * @return bieżąca strategia
     */
    public TreeTraversalStrategy<T> getTraversalStrategy() {
        return this.traversalStrategy;
    }

    /**
     * Wykonuje przeszukiwanie drzewa przy użyciu aktualnie ustawionej strategii.
     *
     * @return własna lista MyList elementów w kolejności ustalonej przez strategię
     */
    public MyList<T> traverse() {
        return traversalStrategy.traverse(this.root);
    }

    /**
     * Wykonuje przeszukiwanie drzewa przy użyciu podanej strategii bez konieczności
     * trwałej zmiany domyślnej strategii drzewa.
     *
     * @param strategy strategia do wykonania
     * @return własna lista MyList elementów
     * @throws IllegalArgumentException jeśli strategia jest null
     */
    public MyList<T> traverse(TreeTraversalStrategy<T> strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategia przeszukiwania nie może być null");
        }
        return strategy.traverse(this.root);
    }

    /**
     * Przeszukiwanie wszerz (BFS) zrealizowane przy użyciu własnej kolejki opartej na Node.
     *
     * @return własna lista MyList elementów w porządku poziomami
     */
    public MyList<T> bfs() {
        return new BfsTraversalStrategy<T>().traverse(this.root);
    }

    /**
     * Przeszukiwanie w głąb (DFS) zrealizowane przy użyciu własnego stosu opartego na Node.
     * Domyślnie wykonuje przejście pre-order.
     *
     * @return własna lista MyList elementów
     */
    public MyList<T> dfs() {
        return new DfsPreOrderTraversalStrategy<T>().traverse(this.root);
    }

    /**
     * Przeszukiwanie w głąb (DFS) w wybranym porządku.
     *
     * @param order porządek przejścia DFS
     * @return własna lista MyList elementów
     */
    public MyList<T> dfs(DfsOrder order) {
        return new DfsTraversalStrategy<T>(order).traverse(this.root);
    }

    /**
     * Przejście in-order (Left, Root, Right). Zwraca elementy posortowane rosnąco.
     *
     * @return posortowana lista elementów
     */
    public MyList<T> inOrder() {
        return new DfsInOrderTraversalStrategy<T>().traverse(this.root);
    }

    /**
     * Przejście pre-order (Root, Left, Right).
     *
     * @return lista elementów
     */
    public MyList<T> preOrder() {
        return new DfsPreOrderTraversalStrategy<T>().traverse(this.root);
    }

    /**
     * Przejście post-order (Left, Right, Root).
     *
     * @return lista elementów
     */
    public MyList<T> postOrder() {
        return new DfsPostOrderTraversalStrategy<T>().traverse(this.root);
    }

    // ==========================================
    // PODSTAWOWE METODY DRZEWA BST
    // ==========================================

    /**
     * Wstawia nowy element do drzewa BST z zachowaniem własności drzewa poszukiwań.
     *
     * @param value wartość do wstawienia
     * @return true jeśli wstawiono element, false jeśli wartość już istniała w drzewie
     * @throws IllegalArgumentException jeśli przekazana wartość jest null
     */
    public boolean insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Nie można wstawić null do drzewa BST");
        }

        if (root == null) {
            root = new BSTNode<>(value);
            size++;
            return true;
        }

        BSTNode<T> current = root;
        while (true) {
            int cmp = value.compareTo(current.getValue());
            if (cmp == 0) {
                // Duplikaty nie są dodawane
                return false;
            } else if (cmp < 0) {
                if (current.getLeft() == null) {
                    current.setLeft(new BSTNode<>(value));
                    size++;
                    return true;
                }
                current = current.getLeft();
            } else {
                if (current.getRight() == null) {
                    current.setRight(new BSTNode<>(value));
                    size++;
                    return true;
                }
                current = current.getRight();
            }
        }
    }

    /**
     * Alias dla metody {@link #insert(Comparable)}.
     *
     * @param value wartość do wstawienia
     * @return true jeśli wstawiono element, false jeśli wartość już istniała
     */
    public boolean add(T value) {
        return insert(value);
    }

    /**
     * Wstawia wiele elementów do drzewa BST.
     *
     * @param values elementy do wstawienia
     */
    @SafeVarargs
    public final void insertAll(T... values) {
        if (values != null) {
            for (T val : values) {
                insert(val);
            }
        }
    }

    /**
     * Wstawia elementy z własnej listy MyList do drzewa BST.
     *
     * @param values elementy do wstawienia
     */
    public void insertAll(MyList<T> values) {
        if (values != null) {
            for (int i = 0; i < values.size(); i++) {
                insert(values.get(i));
            }
        }
    }

    /**
     * Sprawdza, czy drzewo zawiera wskazaną wartość.
     *
     * @param value szukana wartość
     * @return true jeśli element występuje w drzewie, false w przeciwnym razie
     */
    public boolean contains(T value) {
        if (value == null || root == null) {
            return false;
        }

        BSTNode<T> current = root;
        while (current != null) {
            int cmp = value.compareTo(current.getValue());
            if (cmp == 0) {
                return true;
            } else if (cmp < 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return false;
    }

    /**
     * Usuwa wskazaną wartość z drzewa BST z zachowaniem własności BST.
     * Obsługuje 3 przypadki:
     * 1. Węzeł jest liściem
     * 2. Węzeł ma jedno dziecko
     * 3. Węzeł ma dwoje dzieci (zastąpienie przez następnika in-order)
     *
     * @param value wartość do usunięcia
     * @return true jeśli element został usunięty, false w przeciwnym razie
     */
    public boolean remove(T value) {
        if (value == null || root == null) {
            return false;
        }

        boolean[] removed = new boolean[1];
        root = removeNode(root, value, removed);
        if (removed[0]) {
            size--;
        }
        return removed[0];
    }

    private BSTNode<T> removeNode(BSTNode<T> current, T value, boolean[] removed) {
        if (current == null) {
            return null;
        }

        int cmp = value.compareTo(current.getValue());
        if (cmp < 0) {
            current.setLeft(removeNode(current.getLeft(), value, removed));
        } else if (cmp > 0) {
            current.setRight(removeNode(current.getRight(), value, removed));
        } else {
            removed[0] = true;

            // Przypadek 1 i 2: Brak lewego dziecka lub brak dzieci
            if (current.getLeft() == null) {
                return current.getRight();
            }
            // Przypadek 2: Brak prawego dziecka
            if (current.getRight() == null) {
                return current.getLeft();
            }

            // Przypadek 3: Dwoje dzieci - znajdujemy następnika (min w prawym poddrzewie)
            BSTNode<T> successor = findMinNode(current.getRight());
            current.setValue(successor.getValue());
            current.setRight(removeNode(current.getRight(), successor.getValue(), new boolean[1]));
        }

        return current;
    }

    private BSTNode<T> findMinNode(BSTNode<T> node) {
        BSTNode<T> current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    private BSTNode<T> findMaxNode(BSTNode<T> node) {
        BSTNode<T> current = node;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current;
    }

    /**
     * Zwraca najmniejszą wartość w drzewie BST.
     *
     * @return minimalna wartość
     * @throws RuntimeException jeśli drzewo jest puste
     */
    public T findMin() {
        if (isEmpty()) {
            throw new RuntimeException("Drzewo jest puste");
        }
        return findMinNode(root).getValue();
    }

    /**
     * Zwraca największą wartość w drzewie BST.
     *
     * @return maksymalna wartość
     * @throws RuntimeException jeśli drzewo jest puste
     */
    public T findMax() {
        if (isEmpty()) {
            throw new RuntimeException("Drzewo jest puste");
        }
        return findMaxNode(root).getValue();
    }

    /**
     * Zwraca liczbę węzłów w drzewie.
     *
     * @return liczba elementów
     */
    public int size() {
        return size;
    }

    /**
     * Sprawdza, czy drzewo jest puste.
     *
     * @return true jeśli drzewo jest puste, false w przeciwnym razie
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Usuwa wszystkie elementy z drzewa.
     */
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Oblicza wysokość drzewa (liczba poziomów).
     *
     * @return wysokość drzewa
     */
    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(BSTNode<T> node) {
        if (node == null) {
            return 0;
        }
        int leftH = calculateHeight(node.getLeft());
        int rightH = calculateHeight(node.getRight());
        return 1 + (leftH > rightH ? leftH : rightH);
    }

    /**
     * Zwraca referencję do korzenia drzewa.
     *
     * @return korzeń drzewa
     */
    public BSTNode<T> getRoot() {
        return root;
    }

    @Override
    public String toString() {
        return "BinarySearchTree(size=" + size + ", inOrder=" + inOrder() + ")";
    }
}
