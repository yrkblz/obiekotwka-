package datastructures;

/**
 * Abstrakcyjna klasa bazowa dla struktur danych (Stos, Kolejka),
 * dokładnie odpowiadająca schematowi z wykładu (tablicy):
 *
 * Abstract
 * - size
 * • add(T val)
 * • T remove()
 * • add(AbstractDataStruct other)
 * • isEmpty()
 * • size()
 *
 * Wszystkie struktury bazują na węzłach (Node) i nie korzystają z biblioteki java.util.*.
 *
 * @param <T> generyczny typ danych przechowywanych w strukturze
 */
public abstract class AbstractDataStruct<T> {

    /**
     * Liczba elementów aktualnie przechowywanych w strukturze danych (- size).
     */
    protected int size;

    /**
     * Konstruktor inicjalizujący pustą strukturę danych.
     */
    public AbstractDataStruct() {
        this.size = 0;
    }

    /**
     * Zwraca liczbę elementów w strukturze (size()).
     *
     * @return liczba elementów
     */
    public int size() {
        return size;
    }

    /**
     * Sprawdza, czy struktura danych jest pusta (isEmpty()).
     *
     * @return true, jeśli struktura nie zawiera elementów; false w przeciwnym razie
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Dodaje pojedynczy element do struktury danych (add(T val)).
     *
     * @param val element do dodania
     */
    public abstract void add(T val);

    /**
     * Pobiera i usuwa element ze struktury danych (T remove()).
     *
     * @return usunięty element
     * @throws RuntimeException jeśli struktura jest pusta
     */
    public abstract T remove();

    /**
     * Dodaje elementy z innej struktury danych (add(Abstr...)).
     *
     * @param other inna struktura danych
     */
    public abstract void add(AbstractDataStruct<T> other);

    /**
     * Zwraca element z początku/wierzchołka bez usuwania.
     *
     * @return element z początku/wierzchołka
     * @throws RuntimeException jeśli struktura jest pusta
     */
    public abstract T peek();

    /**
     * Usuwa wszystkie elementy ze struktury.
     */
    public abstract void clear();

    /**
     * Sprawdza, czy dany element znajduje się w strukturze.
     *
     * @param val poszukiwany element
     * @return true jeśli znaleziono, false w przeciwnym razie
     */
    public abstract boolean contains(T val);

    /**
     * Konwertuje strukturę do własnej listy (MyList) opartej na Node.
     *
     * @return własna lista elementów
     */
    public abstract MyList<T> toList();

    @Override
    public abstract String toString();
}
