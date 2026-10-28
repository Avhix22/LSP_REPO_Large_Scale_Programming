package org.howard.edu.lsp.assignment5;

import java.util.Iterator;
import java.util.TreeSet;

/**
 * A mathematical set of integers. A set never contains duplicate values.
 *
 * <p>Elements are kept in ascending order internally, so {@link #toString()}
 * always lists them from smallest to largest. Every operation that returns an
 * {@code IntegerSet} builds a new, independent set and leaves both input sets
 * unchanged.</p>
 */
public class IntegerSet {

    /** The elements of this set, stored in ascending order. */
    private final TreeSet<Integer> elements;

    /**
     * Creates a new, empty set.
     */
    public IntegerSet() {
        elements = new TreeSet<>();
    }

    /**
     * Removes every element, leaving this set empty.
     */
    public void clear() {
        elements.clear();
    }

    /**
     * Returns the number of elements in this set.
     *
     * @return the number of distinct integers in this set
     */
    public int length() {
        return elements.size();
    }

    /**
     * Checks whether this set and another set contain exactly the same
     * elements. The order in which elements were added does not matter.
     *
     * @param b the set to compare with this set
     * @return {@code true} if both sets contain the same elements;
     *         {@code false} otherwise, including when {@code b} is {@code null}
     */
    public boolean equals(IntegerSet b) {
        if (b == null) {
            return false;
        }
        return elements.equals(b.elements);
    }

    /**
     * Checks whether a value is an element of this set.
     *
     * @param value the integer to look for
     * @return {@code true} if {@code value} is in this set; {@code false} otherwise
     */
    public boolean contains(int value) {
        return elements.contains(value);
    }

    /**
     * Returns the largest element in this set.
     *
     * @return the largest integer in this set
     * @throws IllegalStateException if this set is empty
     */
    public int largest() {
        if (elements.isEmpty()) {
            throw new IllegalStateException("Cannot find the largest element of an empty set.");
        }
        return elements.last();
    }

    /**
     * Returns the smallest element in this set.
     *
     * @return the smallest integer in this set
     * @throws IllegalStateException if this set is empty
     */
    public int smallest() {
        if (elements.isEmpty()) {
            throw new IllegalStateException("Cannot find the smallest element of an empty set.");
        }
        return elements.first();
    }

    /**
     * Adds a value to this set. If the value is already present, the set is
     * unchanged.
     *
     * @param item the integer to add
     */
    public void add(int item) {
        elements.add(item);
    }

    /**
     * Removes a value from this set. If the value is not present, the set is
     * unchanged.
     *
     * @param item the integer to remove
     */
    public void remove(int item) {
        elements.remove(item);
    }

    /**
     * Returns a new set containing every element that is in this set, in
     * {@code b}, or in both.
     *
     * @param b the other set
     * @return a new set holding the union of this set and {@code b}
     */
    public IntegerSet union(IntegerSet b) {
        IntegerSet result = copy();
        result.elements.addAll(b.elements);
        return result;
    }

    /**
     * Returns a new set containing only the elements found in both this set
     * and {@code b}.
     *
     * @param b the other set
     * @return a new set holding the intersection of this set and {@code b}
     */
    public IntegerSet intersect(IntegerSet b) {
        IntegerSet result = copy();
        result.elements.retainAll(b.elements);
        return result;
    }

    /**
     * Returns a new set containing the elements of this set that are not in
     * {@code b}.
     *
     * @param b the set whose elements are excluded
     * @return a new set holding this set minus {@code b}
     */
    public IntegerSet diff(IntegerSet b) {
        IntegerSet result = copy();
        result.elements.removeAll(b.elements);
        return result;
    }

    /**
     * Returns a new set containing the elements of {@code b} that are not in
     * this set. This is the assignment-specific definition of complement,
     * equivalent to {@code b.diff(this)}.
     *
     * @param b the set whose elements are kept when absent from this set
     * @return a new set holding {@code b} minus this set
     */
    public IntegerSet complement(IntegerSet b) {
        IntegerSet result = b.copy();
        result.elements.removeAll(elements);
        return result;
    }

    /**
     * Checks whether every element of this set is also in {@code b}. An empty
     * set is a subset of every set.
     *
     * @param b the possible superset
     * @return {@code true} if this set is a subset of {@code b}; {@code false} otherwise
     */
    public boolean isSubsetOf(IntegerSet b) {
        return b.elements.containsAll(elements);
    }

    /**
     * Checks whether this set and {@code b} have no elements in common. An
     * empty set is disjoint from every set.
     *
     * @param b the other set
     * @return {@code true} if the sets share no elements; {@code false} otherwise
     */
    public boolean isDisjoint(IntegerSet b) {
        for (Integer value : elements) {
            if (b.elements.contains(value)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns a new set containing the elements that are in exactly one of
     * this set and {@code b}, but not in both.
     *
     * @param b the other set
     * @return a new set holding the symmetric difference of this set and {@code b}
     */
    public IntegerSet symmetricDiff(IntegerSet b) {
        IntegerSet result = union(b);
        result.elements.removeAll(intersect(b).elements);
        return result;
    }

    /**
     * Checks whether this set has no elements.
     *
     * @return {@code true} if this set is empty; {@code false} otherwise
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Returns the elements in ascending order, separated by a comma and one
     * space, inside square brackets, for example {@code [-3, 0, 8, 15]}. An
     * empty set returns {@code []}.
     *
     * @return the formatted contents of this set
     */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        Iterator<Integer> values = elements.iterator();
        while (values.hasNext()) {
            text.append(values.next());
            if (values.hasNext()) {
                text.append(", ");
            }
        }
        text.append("]");
        return text.toString();
    }

    /**
     * Creates a new set with the same elements as this one, so that changes
     * to the copy never affect this set.
     *
     * @return an independent copy of this set
     */
    private IntegerSet copy() {
        IntegerSet result = new IntegerSet();
        result.elements.addAll(elements);
        return result;
    }
}
