import java.util.LinkedList;
import java.util.ListIterator;

public class Polynomial {
    private LinkedList<Term> terms;

    /**
     * Constructs an empty Polynomial.
     */
    public Polynomial() {
        // TODO: Initialize the LinkedList of Term objects
    }

    /**
     * Returns a ListIterator over the terms in this Polynomial.
     */
    public ListIterator<Term> iterator() {
        // TODO: Return a ListIterator from terms
        return null;
    }

    /**
     * Adds a term with the given coefficient and power.
     * If a term with the same power already exists, combines them;
     * otherwise adds a new Term to the list.
     */
    public void addTerm(double coefficient, int power) {
        // TODO: Use a ListIterator to search for an existing term of the same power
    }

    /**
     * Returns a string representation of the polynomial with '+'
     * between terms (and no leading or trailing '+').
     */
    @Override
    public String toString() {
        // TODO: Use an iterator to traverse terms and format output
        return "";
    }

    /**
     * Returns a new Polynomial equal to this + other without modifying
     * either input polynomial.
     */
    public Polynomial add(Polynomial other) {
        // TODO: Build and return a new Polynomial representing the sum
        return null;
    }

    /**
     * Returns a new Polynomial equal to this * other without modifying
     * either input polynomial.
     */
    public Polynomial multiply(Polynomial other) {
        // TODO: Multiply terms and use addTerm to combine like powers
        return null;
    }
}
