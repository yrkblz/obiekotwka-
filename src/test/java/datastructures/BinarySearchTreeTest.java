package datastructures;

import datastructures.bst.BinarySearchTree;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testy jednostkowe klasy BinarySearchTree opartej na Node")
class BinarySearchTreeTest {

    private BinarySearchTree<Integer> bst;

    @BeforeEach
    void setUp() {
        bst = new BinarySearchTree<>();
    }

    @Test
    @DisplayName("Początkowy stan drzewa powinien być pusty")
    void testInitialState() {
        assertTrue(bst.isEmpty());
        assertEquals(0, bst.size());
        assertEquals(0, bst.getHeight());
        assertNull(bst.getRoot());
        assertThrows(RuntimeException.class, () -> bst.findMin());
        assertThrows(RuntimeException.class, () -> bst.findMax());
    }

    @Test
    @DisplayName("Wstawianie elementów (insert/add) powinno poprawnie powiększać drzewo")
    void testInsertElements() {
        assertTrue(bst.insert(50));
        assertTrue(bst.insert(30));
        assertTrue(bst.insert(70));
        assertTrue(bst.add(20)); // alias add

        assertFalse(bst.isEmpty());
        assertEquals(4, bst.size());
        assertEquals(MyList.of(20, 30, 50, 70), bst.inOrder());
    }

    @Test
    @DisplayName("Próba wstawienia duplikatu powinna zwrócić false i nie zmieniać rozmiaru")
    void testInsertDuplicates() {
        assertTrue(bst.insert(10));
        assertTrue(bst.insert(20));
        assertEquals(2, bst.size());

        assertFalse(bst.insert(10));
        assertFalse(bst.insert(20));
        assertEquals(2, bst.size());
    }

    @Test
    @DisplayName("Wstawianie null powinno rzucić IllegalArgumentException")
    void testInsertNullThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> bst.insert(null));
        assertThrows(IllegalArgumentException.class, () -> bst.add(null));
    }

    @Test
    @DisplayName("Wstawianie hurtowe metodą insertAll (varargs oraz MyList)")
    void testInsertAll() {
        bst.insertAll(50, 20, 80, 10, 30);
        assertEquals(5, bst.size());
        assertEquals(MyList.of(10, 20, 30, 50, 80), bst.inOrder());

        bst.insertAll(MyList.of(5, 25, 90));
        assertEquals(8, bst.size());
        assertEquals(MyList.of(5, 10, 20, 25, 30, 50, 80, 90), bst.inOrder());
    }

    @Test
    @DisplayName("Metoda contains() powinna poprawnie wyszukiwać elementy w drzewie")
    void testContains() {
        bst.insertAll(50, 25, 75, 10, 30, 60, 90);

        assertTrue(bst.contains(50));
        assertTrue(bst.contains(25));
        assertTrue(bst.contains(75));
        assertTrue(bst.contains(10));
        assertTrue(bst.contains(30));
        assertTrue(bst.contains(60));
        assertTrue(bst.contains(90));

        assertFalse(bst.contains(100));
        assertFalse(bst.contains(0));
        assertFalse(bst.contains(null));
    }

    @Test
    @DisplayName("Metody findMin() i findMax() zwracają odpowiednio najmniejszy i największy element")
    void testFindMinAndMax() {
        bst.insertAll(50, 20, 80, 5, 35, 65, 95);

        assertEquals(5, bst.findMin());
        assertEquals(95, bst.findMax());

        // Pojedynczy węzeł
        BinarySearchTree<Integer> single = new BinarySearchTree<>();
        single.insert(42);
        assertEquals(42, single.findMin());
        assertEquals(42, single.findMax());
    }

    @Test
    @DisplayName("Usuwanie węzła będącego liściem (brak potomków)")
    void testRemoveLeafNode() {
        bst.insertAll(50, 30, 70, 20, 40);

        assertTrue(bst.remove(20));
        assertEquals(4, bst.size());
        assertFalse(bst.contains(20));
        assertEquals(MyList.of(30, 40, 50, 70), bst.inOrder());

        assertTrue(bst.remove(40));
        assertEquals(3, bst.size());
        assertFalse(bst.contains(40));
        assertEquals(MyList.of(30, 50, 70), bst.inOrder());
    }

    @Test
    @DisplayName("Usuwanie węzła z jednym potomkiem (lewym lub prawym)")
    void testRemoveNodeWithOneChild() {
        // Węzeł 30 ma tylko lewego potomka 20; węzeł 70 ma tylko prawego potomka 80
        bst.insertAll(50, 30, 70, 20, 80);

        // Usuwamy węzeł z lewym dzieckiem
        assertTrue(bst.remove(30));
        assertEquals(4, bst.size());
        assertFalse(bst.contains(30));
        assertTrue(bst.contains(20));
        assertEquals(MyList.of(20, 50, 70, 80), bst.inOrder());

        // Usuwamy węzeł z prawym dzieckiem
        assertTrue(bst.remove(70));
        assertEquals(3, bst.size());
        assertFalse(bst.contains(70));
        assertTrue(bst.contains(80));
        assertEquals(MyList.of(20, 50, 80), bst.inOrder());
    }

    @Test
    @DisplayName("Usuwanie węzła z dwojgiem potomków (zastąpienie przez następnika)")
    void testRemoveNodeWithTwoChildren() {
        bst.insertAll(50, 30, 70, 20, 40, 60, 80);

        // Usuwamy węzeł 30 (dzieci: 20 i 40)
        assertTrue(bst.remove(30));
        assertEquals(6, bst.size());
        assertFalse(bst.contains(30));
        assertEquals(MyList.of(20, 40, 50, 60, 70, 80), bst.inOrder());

        // Usuwamy korzeń 50 (dzieci: poddrzewa z korzeniami 40 i 70)
        assertTrue(bst.remove(50));
        assertEquals(5, bst.size());
        assertFalse(bst.contains(50));
        assertEquals(MyList.of(20, 40, 60, 70, 80), bst.inOrder());
    }

    @Test
    @DisplayName("Usuwanie korzenia gdy jest jedynym elementem w drzewie")
    void testRemoveRootSingleNode() {
        bst.insert(100);
        assertTrue(bst.remove(100));
        assertTrue(bst.isEmpty());
        assertEquals(0, bst.size());
        assertNull(bst.getRoot());
    }

    @Test
    @DisplayName("Usuwanie nieistniejącego elementu lub null zwraca false")
    void testRemoveNonExistent() {
        bst.insertAll(10, 20, 30);
        assertFalse(bst.remove(99));
        assertFalse(bst.remove(null));
        assertEquals(3, bst.size());
    }

    @Test
    @DisplayName("Obliczanie wysokości drzewa (getHeight)")
    void testGetHeight() {
        assertEquals(0, bst.getHeight());

        bst.insert(50);
        assertEquals(1, bst.getHeight());

        bst.insert(30);
        bst.insert(70);
        assertEquals(2, bst.getHeight());

        bst.insert(20);
        assertEquals(3, bst.getHeight());

        // Drzewo zdegenerowane (lista)
        BinarySearchTree<Integer> skewed = new BinarySearchTree<>();
        skewed.insertAll(1, 2, 3, 4, 5);
        assertEquals(5, skewed.getHeight());
    }

    @Test
    @DisplayName("Czyszczenie drzewa metodą clear()")
    void testClear() {
        bst.insertAll(50, 25, 75);
        assertFalse(bst.isEmpty());

        bst.clear();
        assertTrue(bst.isEmpty());
        assertEquals(0, bst.size());
        assertNull(bst.getRoot());
        assertEquals(0, bst.getHeight());
    }

    @Test
    @DisplayName("Drzewo BST działa poprawnie dla typu generycznego String")
    void testGenericSupportString() {
        BinarySearchTree<String> stringBst = new BinarySearchTree<>();
        stringBst.insertAll("Ewa", "Adam", "Zofia", "Bartek", "Kamil");

        assertEquals(5, stringBst.size());
        assertEquals("Adam", stringBst.findMin());
        assertEquals("Zofia", stringBst.findMax());
        assertEquals(MyList.of("Adam", "Bartek", "Ewa", "Kamil", "Zofia"), stringBst.inOrder());
    }
}
