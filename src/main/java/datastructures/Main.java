package datastructures;

import datastructures.bst.BinarySearchTree;
import datastructures.bst.strategy.BfsTraversalStrategy;
import datastructures.bst.strategy.DfsInOrderTraversalStrategy;
import datastructures.bst.strategy.DfsOrder;
import datastructures.bst.strategy.DfsPostOrderTraversalStrategy;
import datastructures.bst.strategy.DfsPreOrderTraversalStrategy;

/**
 * Program demonstracyjny prezentujący struktury danych oparte wyłącznie
 * na węzłach (Node) i własnych bibliotekach bez java.util.*.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   DEMO: WŁASNE STRUKTURY DANYCH NA WĘZŁACH (NODE)");
        System.out.println("==================================================\n");

        // 1. Prezentacja Kolejki (Queue - FIFO)
        System.out.println("--- 1. KOLEJKA (Queue na Node: head i tail) ---");
        Queue<String> queue1 = new Queue<>();
        queue1.add("Zadanie 1");
        queue1.add("Zadanie 2");
        System.out.println("Queue 1: " + queue1);

        Queue<String> queue2 = new Queue<>();
        queue2.add("Zadanie 3");
        queue2.add("Zadanie 4");
        System.out.println("Queue 2: " + queue2);

        // Wersja 2 dodawania: dodanie kolejnej kolejki
        queue1.add(queue2);
        System.out.println("Queue 1 po dodaniu Queue 2: " + queue1);
        System.out.print("Pobieranie FIFO (remove): ");
        while (!queue1.isEmpty()) {
            System.out.print(queue1.remove() + " | ");
        }
        System.out.println("\n");

        // 2. Prezentacja Stosu (Stack - LIFO)
        System.out.println("--- 2. STOS (Stack na Node: top) ---");
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(10);
        stack1.push(20);
        System.out.println("Stack 1: " + stack1);

        Stack<Integer> stack2 = new Stack<>();
        stack2.push(30);
        stack2.push(40);
        System.out.println("Stack 2: " + stack2);

        // Wersja 2 dodawania: dodanie kolejnego stosu
        stack1.add(stack2);
        System.out.println("Stack 1 po dodaniu Stack 2: " + stack1);
        System.out.print("Zdejmowanie LIFO (remove): ");
        while (!stack1.isEmpty()) {
            System.out.print(stack1.remove() + " | ");
        }
        System.out.println("\n");

        // 3. Prezentacja Binary Search Tree & Wzorzec Strategii
        System.out.println("--- 3. BINARY SEARCH TREE (BST) & WZORZEC STRATEGII ---");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        /*
         * Budowa drzewa BST:
         *             50
         *           /    \
         *         25      75
         *        /  \    /  \
         *       10  35  60  90
         */
        bst.insertAll(50, 25, 75, 10, 35, 60, 90);
        System.out.println("Rozmiar BST: " + bst.size());
        System.out.println("Wysokość BST: " + bst.getHeight());
        System.out.println("Min: " + bst.findMin() + ", Max: " + bst.findMax());

        System.out.println("\n--- Przeszukania z wykorzystaniem własnej Kolejki i Stosu (Node) ---");

        // Domyślna strategia (BFS z wykorzystaniem Queue na Node)
        System.out.println("Bieżąca strategia (" + bst.getTraversalStrategy().getClass().getSimpleName() + "):");
        System.out.println("traverse() -> " + bst.traverse());

        // Dynamiczna zmiana strategii na DFS Pre-Order (z wykorzystaniem Stack na Node)
        bst.setTraversalStrategy(new DfsPreOrderTraversalStrategy<>());
        System.out.println("\nPo zmianie strategii na DFS Pre-Order (Stack):");
        System.out.println("traverse() -> " + bst.traverse());

        // Dynamiczna zmiana strategii na DFS In-Order (z wykorzystaniem Stack na Node - posortowane!)
        bst.setTraversalStrategy(new DfsInOrderTraversalStrategy<>());
        System.out.println("\nPo zmianie strategii na DFS In-Order (Stack - posortowane):");
        System.out.println("traverse() -> " + bst.traverse());

        // Dynamiczna zmiana strategii na DFS Post-Order (z wykorzystaniem Stack na Node)
        bst.setTraversalStrategy(new DfsPostOrderTraversalStrategy<>());
        System.out.println("\nPo zmianie strategii na DFS Post-Order (Stack):");
        System.out.println("traverse() -> " + bst.traverse());

        // Wywołanie ad-hoc bez zmiany domyślnej strategii:
        System.out.println("\nWywołanie z przekazaniem BFS bezpośrednio: " + bst.traverse(new BfsTraversalStrategy<>()));
        System.out.println("Wygodna metoda bst.bfs(): " + bst.bfs());
        System.out.println("Wygodna metoda bst.dfs(): " + bst.dfs());
        System.out.println("Wygodna metoda bst.dfs(IN_ORDER): " + bst.dfs(DfsOrder.IN_ORDER));

        // Test usuwania z BST
        System.out.println("\n--- Usuwanie z BST ---");
        System.out.println("Usuwamy 25 (węzeł z 2 dziećmi): " + bst.remove(25));
        System.out.println("In-order po usunięciu 25: " + bst.inOrder());
        System.out.println("BFS po usunięciu 25: " + bst.bfs());
        System.out.println("Rozmiar po usunięciu: " + bst.size());

        System.out.println("\n==================================================");
        System.out.println("       WŁASNE BIBLIOTEKI DZIAŁAJĄ POPRAWNIE!      ");
        System.out.println("==================================================");
    }
}
