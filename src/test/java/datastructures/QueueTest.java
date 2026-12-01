package datastructures;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testy jednostkowe własnej klasy Queue opartej na Node")
class QueueTest {

    private Queue<Integer> queue;

    @BeforeEach
    void setUp() {
        queue = new Queue<>();
    }

    @Test
    @DisplayName("Nowo utworzona kolejka powinna być pusta i mieć rozmiar 0")
    void testInitialState() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertNull(queue.getHead());
        assertNull(queue.getTail());
    }

    @Test
    @DisplayName("Dodawanie pojedynczego elementu (add/remove) powinno działać poprawnie na węzłach")
    void testAddSingleElement() {
        queue.add(42);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(42, queue.peek());
        assertEquals(42, queue.remove());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertNull(queue.getHead());
        assertNull(queue.getTail());
    }

    @Test
    @DisplayName("Kolejka powinna zachowywać zasadę FIFO (First-In, First-Out)")
    void testFifoOrder() {
        queue.add(1);
        queue.add(2);
        queue.add(3);

        assertEquals(3, queue.size());
        assertEquals(1, queue.remove());
        assertEquals(2, queue.remove());
        assertEquals(3, queue.remove());
        assertTrue(queue.isEmpty());
    }

    @Test
    @DisplayName("Metoda peek() powinna zwracać pierwszy element bez usuwania go")
    void testPeekDoesNotRemove() {
        queue.add(100);
        queue.add(200);

        assertEquals(100, queue.peek());
        assertEquals(2, queue.size());
        assertEquals(100, queue.peek());
    }

    @Test
    @DisplayName("Pobieranie i podglądanie z pustej kolejki powinno rzucać RuntimeException")
    void testEmptyQueueThrowsException() {
        assertThrows(RuntimeException.class, () -> queue.remove());
        assertThrows(RuntimeException.class, () -> queue.peek());
        assertThrows(RuntimeException.class, () -> queue.dequeue());
    }

    @Test
    @DisplayName("Wersja 2 dodawania: dodawanie innej kolejki tego samego typu")
    void testAddAnotherQueue() {
        queue.add(1);
        queue.add(2);

        Queue<Integer> other = new Queue<>();
        other.add(3);
        other.add(4);
        other.add(5);

        // Dodajemy inną kolejkę
        queue.add(other);

        // Bieżąca kolejka ma teraz [1, 2, 3, 4, 5]
        assertEquals(5, queue.size());
        assertEquals(MyList.of(1, 2, 3, 4, 5), queue.toList());

        // Kolejka źródłowa pozostała nienaruszona
        assertEquals(3, other.size());
        assertEquals(MyList.of(3, 4, 5), other.toList());
    }

    @Test
    @DisplayName("Dodawanie kolejki do samej siebie (self-add) powinno działać bezpiecznie")
    void testAddSelfQueue() {
        queue.add(10);
        queue.add(20);

        queue.add(queue);

        assertEquals(4, queue.size());
        assertEquals(MyList.of(10, 20, 10, 20), queue.toList());
    }

    @Test
    @DisplayName("Dodawanie pustej kolejki nie powinno zmieniać bieżącej kolejki")
    void testAddEmptyQueue() {
        queue.add(1);
        Queue<Integer> emptyQueue = new Queue<>();

        queue.add(emptyQueue);
        assertEquals(1, queue.size());
        assertEquals(1, queue.peek());
    }

    @Test
    @DisplayName("Próba dodania null zamiast kolejki powinna rzucić IllegalArgumentException")
    void testAddNullQueueThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> queue.add((Queue<Integer>) null));
        assertThrows(IllegalArgumentException.class, () -> queue.add((AbstractDataStruct<Integer>) null));
    }

    @Test
    @DisplayName("Aliasy enqueue i dequeue powinny działać identycznie jak add i remove")
    void testEnqueueAndDequeueAliases() {
        queue.enqueue(10);
        queue.enqueue(20);

        Queue<Integer> secondQueue = new Queue<>();
        secondQueue.enqueue(30);
        queue.enqueue(secondQueue);

        assertEquals(3, queue.size());
        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    @DisplayName("Metoda contains() powinna poprawnie weryfikować obecność elementów")
    void testContains() {
        queue.add(5);
        queue.add(15);
        queue.add(25);

        assertTrue(queue.contains(5));
        assertTrue(queue.contains(15));
        assertTrue(queue.contains(25));
        assertFalse(queue.contains(99));
        assertFalse(queue.contains(null));
    }

    @Test
    @DisplayName("Metoda clear() powinna czyścić kolejkę")
    void testClear() {
        queue.add(1);
        queue.add(2);
        assertFalse(queue.isEmpty());

        queue.clear();
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertThrows(RuntimeException.class, () -> queue.peek());
    }

    @Test
    @DisplayName("toList() zwraca własną listę MyList z elementami w kolejności FIFO")
    void testToList() {
        queue.add(10);
        queue.add(20);
        queue.add(30);

        MyList<Integer> list = queue.toList();
        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    @DisplayName("Kolejka jest generyczna i poprawnie obsługuje różne typy danych (np. String, obiekty)")
    void testGenericSupport() {
        Queue<String> stringQueue = new Queue<>();
        stringQueue.add("Ala");
        stringQueue.add("ma");
        stringQueue.add("kota");

        assertEquals(3, stringQueue.size());
        assertEquals("Ala", stringQueue.remove());
        assertEquals("ma", stringQueue.remove());
        assertEquals("kota", stringQueue.remove());
    }

    @Test
    @DisplayName("Metoda toString() zwraca czytelną reprezentację tekstową")
    void testToString() {
        queue.add(1);
        queue.add(2);
        assertEquals("Queue[1, 2]", queue.toString());
    }
}
