# Laboratorium 1: Data Structures & Binary Search Tree (Java)
### Implementacja w 100% na własnych strukturach węzłowych (`Node`) bez użycia kolekcji `java.util.*`

Projekt zrealizowany w ramach przedmiotu **Projektowanie Obiektowe**, ściśle według schematów przedstawionych na tablicy.

---

## 📋 Zgodność z tablicą i wymaganiami

### 1. Klasa Węzła: `Node<T>`
Zgodnie z tablicą:
```java
public class Node<T> {
    public T value;
    public Node<T> next;

    public Node(T value) {
        this.value = value;
    }
}
```

### 2. Klasa Abstrakcyjna: `AbstractDataStruct<T>`
Zawiera dokładnie elementy wskazane w ramce na tablicy:
- Pole: `protected int size;`
- Metoda: `public abstract void add(T val);`
- Metoda: `public abstract T remove();`
- Metoda: `public abstract void add(AbstractDataStruct<T> other);`
- Metoda: `public boolean isEmpty();`
- Metoda: `public int size();`

### 3. Kolejka: `Queue<T>`
- Posiada wskaźniki `head` oraz `tail` (`Kolejka = head i tail`).
- `add(T val)`:
  - gdy pusta: `head = tail = new Node(val)`
  - w p.p.: `tail.next = new Node(val); tail = new Node(val);`
- `remove()`:
  - `head = head.next; size--;`
- Wersja 2 dodawania: `add(Queue<T> otherQueue)` – przepisuje elementy z innej kolejki za pomocą wskaźników węzłów (`Node`), bez użycia żadnych list z Javy.
- Aliasy: `enqueue` -> `add`, `dequeue` -> `remove`.

### 4. Stos: `Stack<T>`
- Posiada wskaźnik `top` (`Stos = top`).
- `add(T val)` (push):
  - `newNode.next = top; top = newNode; size++;`
- `remove()` (pop):
  - `top = top.next; size--;`
- Wersja 2 dodawania: `add(Stack<T> otherStack)` – umieszcza elementy drugiego stosu na wierzchu, zachowując ich kolejność przy pomocy własnego stosu pomocniczego.
- Aliasy: `push` -> `add`, `pop` -> `remove`.

### 5. Własna lista: `MyList<T>`
- Stworzona w 100% od zera na węzłach (`Node<T>`), zastępuje `java.util.List` / `java.util.ArrayList`.
- Posiada metody: `add`, `get`, `size`, `isEmpty`, `contains`, `clear`, `of(...)`, `equals`, `toString`.

### 6. Binary Search Tree: `BinarySearchTree<T>` & Wzorzec Strategii
- Węzły drzewa: `BSTNode<T>` (`value`, `left`, `right`).
- Operacje BST: `insert`, `add`, `contains`, `remove` (3 przypadki: liść, 1 dziecko, 2 dzieci z następnikiem in-order), `findMin`, `findMax`, `getHeight`, `size`, `isEmpty`, `clear`.
- **Wzorzec Strategii (Strategy Pattern):**
  - Interfejs `TreeTraversalStrategy<T>` zwracający `MyList<T>`.
  - **BFS** (`BfsTraversalStrategy<T>`): przeszukiwanie wszerz wykorzystujące **własną klasę `Queue<BSTNode<T>>`**.
  - **DFS** (`DfsPreOrderTraversalStrategy<T>`, `DfsInOrderTraversalStrategy<T>`, `DfsPostOrderTraversalStrategy<T>`, `DfsTraversalStrategy<T>`): przeszukiwanie w głąb wykorzystujące **własną klasę `Stack<BSTNode<T>>`**.
  - Dynamiczna zmiana strategii w klasie BST (`setTraversalStrategy`, `traverse`).

---

## 🧪 Testy jednostkowe JUnit 5

Wszystkie testy korzystają wyłącznie z własnych klas i asercji JUnit:
- `QueueTest` (15 testów)
- `StackTest` (15 testów)
- `BinarySearchTreeTest` (15 testów)
- `TraversalStrategyTest` (10 testów)

**Razem: 55 testów, 100% sukcesu.**

---

## 🚀 Uruchomienie

Kompilacja i uruchomienie testów:
```bash
mvn test
```

Uruchomienie programu demonstracyjnego:
```bash
java -cp target/classes datastructures.Main
```
