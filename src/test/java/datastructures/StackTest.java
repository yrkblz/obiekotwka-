package datastructures;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testy jednostkowe własnej klasy Stack opartej na Node")
class StackTest {

    private Stack<Integer> stack;

    @BeforeEach
    void setUp() {
        stack = new Stack<>();
    }

    @Test
    @DisplayName("Nowo utworzony stos powinien być pusty i mieć rozmiar 0")
    void testInitialState() {
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertNull(stack.getTop());
    }

    @Test
    @DisplayName("Dodawanie pojedynczego elementu (add/remove) powinno działać poprawnie na węzłach")
    void testAddSingleElement() {
        stack.add(10);
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        assertEquals(10, stack.peek());
        assertEquals(10, stack.remove());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertNull(stack.getTop());
    }

    @Test
    @DisplayName("Stos powinien zachowywać zasadę LIFO (Last-In, First-Out)")
    void testLifoOrder() {
        stack.add(1);
        stack.add(2);
        stack.add(3);

        assertEquals(3, stack.size());
        assertEquals(3, stack.remove());
        assertEquals(2, stack.remove());
        assertEquals(1, stack.remove());
        assertTrue(stack.isEmpty());
    }

    @Test
    @DisplayName("Metoda peek() powinna zwracać wierzchołek stosu bez usuwania go")
    void testPeekDoesNotRemove() {
        stack.add(50);
        stack.add(100);

        assertEquals(100, stack.peek());
        assertEquals(2, stack.size());
        assertEquals(100, stack.peek());
    }

    @Test
    @DisplayName("Pobieranie i podglądanie z pustego stosu powinno rzucać RuntimeException")
    void testEmptyStackThrowsException() {
        assertThrows(RuntimeException.class, () -> stack.remove());
        assertThrows(RuntimeException.class, () -> stack.peek());
        assertThrows(RuntimeException.class, () -> stack.pop());
    }

    @Test
    @DisplayName("Wersja 2 dodawania: dodawanie innego stosu tego samego typu")
    void testAddAnotherStack() {
        // stack: bottom -> [1, 2] -> top
        stack.add(1);
        stack.add(2);

        // other: bottom -> [3, 4, 5] -> top
        Stack<Integer> other = new Stack<>();
        other.add(3);
        other.add(4);
        other.add(5);

        // Położenie stosu 'other' na wierzch 'stack':
        // Nowy wierzchołek to 5, pod nim 4, pod nim 3, pod nim 2, na samym dnie 1.
        stack.add(other);

        assertEquals(5, stack.size());
        assertEquals(5, stack.peek());

        // Zdejmowanie z nowego stosu powinno zwrócić: 5, 4, 3, 2, 1
        assertEquals(5, stack.pop());
        assertEquals(4, stack.pop());
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
        assertTrue(stack.isEmpty());

        // Stos źródłowy pozostał niezmieniony
        assertEquals(3, other.size());
        assertEquals(5, other.peek());
    }

    @Test
    @DisplayName("Dodawanie stosu do samego siebie (self-add) powinno działać bezpiecznie")
    void testAddSelfStack() {
        stack.add(1);
        stack.add(2); // top is 2

        stack.add(stack);

        assertEquals(4, stack.size());
        // Stos po dodaniu samego siebie: [bottom: 1, 2, 1, top: 2]
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
    }

    @Test
    @DisplayName("Dodawanie pustego stosu nie powinno zmieniać bieżącego stosu")
    void testAddEmptyStack() {
        stack.add(7);
        Stack<Integer> emptyStack = new Stack<>();

        stack.add(emptyStack);
        assertEquals(1, stack.size());
        assertEquals(7, stack.peek());
    }

    @Test
    @DisplayName("Próba dodania null zamiast stosu powinna rzucić IllegalArgumentException")
    void testAddNullStackThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> stack.add((Stack<Integer>) null));
        assertThrows(IllegalArgumentException.class, () -> stack.add((AbstractDataStruct<Integer>) null));
    }

    @Test
    @DisplayName("Aliasy push i pop powinny działać identycznie jak add i remove")
    void testPushAndPopAliases() {
        stack.push(10);
        stack.push(20);

        Stack<Integer> another = new Stack<>();
        another.push(30);
        stack.push(another);

        assertEquals(3, stack.size());
        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    @DisplayName("Metoda contains() powinna poprawnie weryfikować obecność elementów na stosie")
    void testContains() {
        stack.add(10);
        stack.add(20);
        stack.add(30);

        assertTrue(stack.contains(10));
        assertTrue(stack.contains(20));
        assertTrue(stack.contains(30));
        assertFalse(stack.contains(999));
        assertFalse(stack.contains(null));
    }

    @Test
    @DisplayName("Metoda clear() powinna czyścić stos")
    void testClear() {
        stack.add(1);
        stack.add(2);
        assertFalse(stack.isEmpty());

        stack.clear();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertThrows(RuntimeException.class, () -> stack.peek());
    }

    @Test
    @DisplayName("toList() zwraca własną listę MyList od wierzchołka do dna")
    void testToList() {
        stack.add(1);
        stack.add(2);
        stack.add(3);

        MyList<Integer> list = stack.toList();
        assertEquals(3, list.size());
        assertEquals(3, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(1, list.get(2));
    }

    @Test
    @DisplayName("Stos jest generyczny i poprawnie obsługuje różne typy danych (np. obiekty, String)")
    void testGenericSupport() {
        Stack<String> stringStack = new Stack<>();
        stringStack.push("Java");
        stringStack.push("Object-Oriented");
        stringStack.push("Programming");

        assertEquals(3, stringStack.size());
        assertEquals("Programming", stringStack.pop());
        assertEquals("Object-Oriented", stringStack.pop());
        assertEquals("Java", stringStack.pop());
    }

    @Test
    @DisplayName("Metoda toString() zwraca czytelną reprezentację tekstową")
    void testToString() {
        stack.add(1);
        stack.add(2);
        assertEquals("Stack[top -> 2, 1]", stack.toString());
    }
}
