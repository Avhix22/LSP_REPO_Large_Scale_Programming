package org.howard.edu.lsp.assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Assignment 6: JUnit 5 tests for IntegerSet.
 *
 * Complete every TODO. Do not remove, rename, or disable test methods.
 * Each test must contain meaningful assertions and run independently.
 */
public class IntegerSetTest {

    /**
     * Builds a brand-new IntegerSet holding the given values. Every call
     * returns a fresh object, so tests never share mutable state.
     *
     * @param values the integers to add, in the order given
     * @return a new IntegerSet containing those values
     */
    private static IntegerSet setOf(int... values) {
        IntegerSet set = new IntegerSet();
        for (int value : values) {
            set.add(value);
        }
        return set;
    }

    // ===== clear() =====

    /**
     * Create a populated set; call clear(); assert that it is empty and its length is zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsPopulatedSet() {
        // Arrange
        IntegerSet set = setOf(1, 2, 3);
        assertEquals(3, set.length());

        // Act
        set.clear();

        // Assert
        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
        assertFalse(set.contains(1));
        assertFalse(set.contains(2));
        assertFalse(set.contains(3));
        assertEquals("[]", set.toString());
    }

    /**
     * Clear an already empty set; verify it remains empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsEmptySet() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        set.clear();

        // Assert
        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
        assertEquals("[]", set.toString());
    }

    // ===== length() =====

    /**
     * Add repeated and unique integers; assert the number of distinct elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthCountsUniqueElements() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        set.add(5);
        set.add(5);
        set.add(-2);
        set.add(7);
        set.add(-2);
        set.add(5);

        // Assert
        assertEquals(3, set.length());
        assertEquals("[-2, 5, 7]", set.toString());
    }

    /**
     * Verify a new empty set has length zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthEmptySetLength() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        int length = set.length();

        // Assert
        assertEquals(0, length);
    }

    // ===== equals() =====

    /**
     * Construct sets with identical elements in different insertion orders; assert equality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsIgnoresInsertionOrder() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(4, 2, 3, 1);

        // Act
        boolean aEqualsB = a.equals(b);
        boolean bEqualsA = b.equals(a);

        // Assert
        assertTrue(aEqualsB);
        assertTrue(bEqualsA);
    }

    /**
     * Construct sets of equal length with different elements; assert inequality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsDetectsDifferentContents() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(1, 2, 4);
        assertEquals(a.length(), b.length());

        // Act
        boolean aEqualsB = a.equals(b);
        boolean bEqualsA = b.equals(a);

        // Assert
        assertFalse(aEqualsB);
        assertFalse(bEqualsA);
    }

    /**
     * Verify two separately constructed empty sets compare equal.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsEmptySetsEqual() {
        // Arrange
        IntegerSet a = new IntegerSet();
        IntegerSet b = new IntegerSet();
        assertNotSame(a, b);

        // Act
        boolean aEqualsB = a.equals(b);
        boolean bEqualsA = b.equals(a);

        // Assert
        assertTrue(aEqualsB);
        assertTrue(bEqualsA);
    }

    /**
     * Verify a set equals itself and differs from a set of another size.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet bigger = setOf(1, 2, 3, 4);

        // Act
        boolean selfEqual = a.equals(a);
        boolean aEqualsBigger = a.equals(bigger);
        boolean biggerEqualsA = bigger.equals(a);

        // Assert
        assertTrue(selfEqual);
        assertFalse(aEqualsBigger);
        assertFalse(biggerEqualsA);
    }

    // ===== contains() =====

    /**
     * Verify contains() is true for a present element and false for an absent one.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsPresentAndAbsent() {
        // Arrange
        IntegerSet set = setOf(-4, 0, 9);

        // Act
        boolean hasNine = set.contains(9);
        boolean hasNegativeFour = set.contains(-4);
        boolean hasFive = set.contains(5);

        // Assert
        assertTrue(hasNine);
        assertTrue(hasNegativeFour);
        assertFalse(hasFive);
    }

    /**
     * Verify an empty set does not contain an arbitrary integer.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsEmptySetContainsNothing() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act + Assert
        assertFalse(set.contains(0));
        assertFalse(set.contains(42));
        assertFalse(set.contains(-1));
    }

    // ===== largest() =====

    /**
     * Verify largest() returns the maximum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestNegativeAndPositiveValues() {
        // Arrange
        IntegerSet mixed = setOf(-10, 0, 25, 7, -3);
        IntegerSet allNegative = setOf(-8, -2, -15);

        // Act
        int mixedLargest = mixed.largest();
        int negativeLargest = allNegative.largest();

        // Assert
        assertEquals(25, mixedLargest);
        assertEquals(-2, negativeLargest);
    }

    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestEmptySetThrowsException() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act + Assert
        assertThrows(IllegalStateException.class, () -> set.largest());
        assertTrue(set.isEmpty());
    }

    // ===== smallest() =====

    /**
     * Verify smallest() returns the minimum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestNegativeAndPositiveValues() {
        // Arrange
        IntegerSet mixed = setOf(4, 0, -12, 30, -1);
        IntegerSet allPositive = setOf(9, 3, 15);

        // Act
        int mixedSmallest = mixed.smallest();
        int positiveSmallest = allPositive.smallest();

        // Assert
        assertEquals(-12, mixedSmallest);
        assertEquals(3, positiveSmallest);
    }

    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestEmptySetThrowsException() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act + Assert
        assertThrows(IllegalStateException.class, () -> set.smallest());
        assertTrue(set.isEmpty());
    }

    // ===== add() =====

    /**
     * Add the same integer repeatedly; verify only one copy exists.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddIgnoresDuplicates() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        set.add(6);
        set.add(6);
        set.add(6);

        // Assert
        assertEquals(1, set.length());
        assertTrue(set.contains(6));
        assertEquals("[6]", set.toString());
    }

    /**
     * Add Integer.MIN_VALUE, Integer.MAX_VALUE, and zero; verify all are represented.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddHandlesIntegerBoundaries() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        set.add(Integer.MAX_VALUE);
        set.add(0);
        set.add(Integer.MIN_VALUE);

        // Assert
        assertEquals(3, set.length());
        assertTrue(set.contains(Integer.MIN_VALUE));
        assertTrue(set.contains(0));
        assertTrue(set.contains(Integer.MAX_VALUE));
        assertEquals(Integer.MIN_VALUE, set.smallest());
        assertEquals(Integer.MAX_VALUE, set.largest());
        assertEquals("[" + Integer.MIN_VALUE + ", 0, " + Integer.MAX_VALUE + "]", set.toString());
    }

    // ===== remove() =====

    /**
     * Remove a present element; verify it is absent and others remain.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveRemovesExistingElement() {
        // Arrange
        IntegerSet set = setOf(1, 2, 3);

        // Act
        set.remove(2);

        // Assert
        assertFalse(set.contains(2));
        assertTrue(set.contains(1));
        assertTrue(set.contains(3));
        assertEquals(2, set.length());
        assertEquals("[1, 3]", set.toString());
    }

    /**
     * Remove an absent element; verify the set is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveIgnoresAbsentElement() {
        // Arrange
        IntegerSet set = setOf(1, 2, 3);

        // Act
        set.remove(99);

        // Assert
        assertEquals(3, set.length());
        assertTrue(set.equals(setOf(1, 2, 3)));
        assertEquals("[1, 2, 3]", set.toString());
    }

    // ===== union() =====

    /**
     * Verify union() contains all distinct elements from two overlapping sets.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testUnionOverlappingSets() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4, 5);

        // Act
        IntegerSet result = a.union(b);

        // Assert
        assertEquals(5, result.length());
        assertEquals("[1, 2, 3, 4, 5]", result.toString());
        assertTrue(result.equals(setOf(1, 2, 3, 4, 5)));
    }

    /**
     * Verify union with an empty set and with the same object.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testUnionEmptyAndSameOperand() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();

        // Act
        IntegerSet withEmpty = a.union(empty);
        IntegerSet emptyWithA = empty.union(a);
        IntegerSet withSelf = a.union(a);

        // Assert
        assertEquals("[1, 2, 3]", withEmpty.toString());
        assertEquals("[1, 2, 3]", emptyWithA.toString());
        assertEquals("[1, 2, 3]", withSelf.toString());
        assertNotSame(a, withEmpty);
        assertNotSame(a, emptyWithA);
        assertNotSame(a, withSelf);
        assertEquals("[1, 2, 3]", a.toString());
        assertTrue(empty.isEmpty());
    }

    /**
     * Verify both inputs remain unchanged; modify the result and verify the inputs are still unchanged.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testUnionDoesNotMutateInputs() {
        // Arrange
        IntegerSet a = setOf(1, 2);
        IntegerSet b = setOf(2, 3);

        // Act
        IntegerSet result = a.union(b);

        // Assert - inputs unchanged by the operation
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        assertEquals("[1, 2, 3]", result.toString());
        assertNotSame(a, result);
        assertNotSame(b, result);

        // Act - modify the result
        result.add(100);
        result.remove(1);
        result.remove(3);

        // Assert - inputs still unchanged after modifying the result
        assertEquals("[2, 100]", result.toString());
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        assertFalse(a.contains(100));
        assertFalse(b.contains(100));
    }

    // ===== intersect() =====

    /**
     * Verify intersection contains exactly the shared elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIntersectOverlappingSets() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(3, 4, 5, 6);

        // Act
        IntegerSet result = a.intersect(b);

        // Assert
        assertEquals(2, result.length());
        assertEquals("[3, 4]", result.toString());
        assertTrue(result.equals(b.intersect(a)));
    }

    /**
     * Verify disjoint intersection is empty and self-intersection is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIntersectDisjointAndSameOperand() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet disjoint = setOf(7, 8);

        // Act
        IntegerSet disjointResult = a.intersect(disjoint);
        IntegerSet selfResult = a.intersect(a);

        // Assert
        assertTrue(disjointResult.isEmpty());
        assertEquals("[]", disjointResult.toString());
        assertEquals("[1, 2, 3]", selfResult.toString());
        assertNotSame(a, selfResult);
        assertEquals("[1, 2, 3]", a.toString());
        assertEquals("[7, 8]", disjoint.toString());
    }

    /**
     * Modify the intersection result and verify both input sets remain unchanged.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testIntersectIndependentResult() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(2, 3, 4);

        // Act
        IntegerSet result = a.intersect(b);
        assertEquals("[2, 3]", result.toString());
        assertNotSame(a, result);
        assertNotSame(b, result);
        result.add(50);
        result.remove(2);

        // Assert
        assertEquals("[3, 50]", result.toString());
        assertEquals("[1, 2, 3]", a.toString());
        assertEquals("[2, 3, 4]", b.toString());
    }

    // ===== diff() =====

    /**
     * Verify A.diff(B) returns elements in A but not B, and distinguish direction.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffDirectionMatters() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(3, 4, 5);

        // Act
        IntegerSet aMinusB = a.diff(b);
        IntegerSet bMinusA = b.diff(a);

        // Assert
        assertEquals("[1, 2]", aMinusB.toString());
        assertEquals("[5]", bMinusA.toString());
        assertFalse(aMinusB.equals(bMinusA));
    }

    /**
     * Verify difference with an empty set and difference with itself.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffEmptyAndSameOperand() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();

        // Act
        IntegerSet aMinusEmpty = a.diff(empty);
        IntegerSet emptyMinusA = empty.diff(a);
        IntegerSet aMinusA = a.diff(a);

        // Assert
        assertEquals("[1, 2, 3]", aMinusEmpty.toString());
        assertNotSame(a, aMinusEmpty);
        assertTrue(emptyMinusA.isEmpty());
        assertTrue(aMinusA.isEmpty());
        assertEquals("[1, 2, 3]", a.toString());
    }

    /**
     * Modify the difference result and verify neither input changes.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testDiffIndependentResult() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4);

        // Act
        IntegerSet result = a.diff(b);
        assertEquals("[1, 2]", result.toString());
        assertNotSame(a, result);
        assertNotSame(b, result);
        result.add(4);
        result.add(9);
        result.remove(1);

        // Assert
        assertEquals("[2, 4, 9]", result.toString());
        assertEquals("[1, 2, 3]", a.toString());
        assertEquals("[3, 4]", b.toString());
    }

    // ===== complement() =====

    /**
     * Verify A.complement(B) returns elements in B but not A.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testComplementReverseDifference() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(2, 3, 4, 5);

        // Act
        IntegerSet result = a.complement(b);

        // Assert
        assertEquals("[4, 5]", result.toString());
        assertFalse(result.contains(1));
        assertTrue(result.equals(b.diff(a)));
        assertFalse(result.equals(a.diff(b)));
    }

    /**
     * Verify complement with an empty receiver and with an empty argument.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testComplementEmptyOperands() {
        // Arrange
        IntegerSet empty = new IntegerSet();
        IntegerSet b = setOf(1, 2, 3);

        // Act
        IntegerSet emptyReceiver = empty.complement(b);
        IntegerSet emptyArgument = b.complement(empty);

        // Assert
        assertEquals("[1, 2, 3]", emptyReceiver.toString());
        assertNotSame(b, emptyReceiver);
        assertTrue(emptyArgument.isEmpty());
        assertEquals("[1, 2, 3]", b.toString());
        assertTrue(empty.isEmpty());
    }

    /**
     * Modify the complement result and verify neither input changes.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testComplementIndependentResult() {
        // Arrange
        IntegerSet a = setOf(1, 2);
        IntegerSet b = setOf(2, 3, 4);

        // Act
        IntegerSet result = a.complement(b);
        assertEquals("[3, 4]", result.toString());
        assertNotSame(a, result);
        assertNotSame(b, result);
        result.add(1);
        result.remove(3);

        // Assert
        assertEquals("[1, 4]", result.toString());
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3, 4]", b.toString());
    }

    // ===== isSubsetOf() =====

    /**
     * Verify a proper subset is recognized.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfProperSubset() {
        // Arrange
        IntegerSet small = setOf(2, 3);
        IntegerSet big = setOf(1, 2, 3, 4);

        // Act
        boolean smallInBig = small.isSubsetOf(big);
        boolean bigInSmall = big.isSubsetOf(small);

        // Assert
        assertTrue(smallInBig);
        assertFalse(bigInSmall);
    }

    /**
     * Verify a set with an element missing from the other set is not a subset.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfNotSubset() {
        // Arrange
        IntegerSet a = setOf(1, 2, 9);
        IntegerSet b = setOf(1, 2, 3, 4);

        // Act
        boolean aInB = a.isSubsetOf(b);

        // Assert
        assertFalse(aInB);
    }

    /**
     * Verify equal sets are subsets of each other.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsSubsetOfEqualSets() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 2, 1);

        // Act
        boolean aInB = a.isSubsetOf(b);
        boolean bInA = b.isSubsetOf(a);

        // Assert
        assertTrue(aInB);
        assertTrue(bInA);
        assertTrue(a.isSubsetOf(a));
    }

    /**
     * Verify the empty set is a subset of a nonempty set, but not vice versa.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfEmptyCases() {
        // Arrange
        IntegerSet empty = new IntegerSet();
        IntegerSet nonEmpty = setOf(5);

        // Act
        boolean emptyInNonEmpty = empty.isSubsetOf(nonEmpty);
        boolean nonEmptyInEmpty = nonEmpty.isSubsetOf(empty);

        // Assert
        assertTrue(emptyInNonEmpty);
        assertFalse(nonEmptyInEmpty);
        assertTrue(empty.isSubsetOf(new IntegerSet()));
    }

    // ===== isDisjoint() =====

    /**
     * Verify disjoint sets return true.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointNoOverlap() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(4, 5, 6);

        // Act
        boolean aDisjointB = a.isDisjoint(b);
        boolean bDisjointA = b.isDisjoint(a);

        // Assert
        assertTrue(aDisjointB);
        assertTrue(bDisjointA);
    }

    /**
     * Verify overlapping sets return false.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointOverlap() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4, 5);

        // Act
        boolean aDisjointB = a.isDisjoint(b);
        boolean bDisjointA = b.isDisjoint(a);

        // Assert
        assertFalse(aDisjointB);
        assertFalse(bDisjointA);
    }

    /**
     * Verify disjointness with an empty set and with the same nonempty object.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointEmptyAndSameOperand() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();

        // Act
        boolean aDisjointEmpty = a.isDisjoint(empty);
        boolean emptyDisjointA = empty.isDisjoint(a);
        boolean aDisjointSelf = a.isDisjoint(a);

        // Assert
        assertTrue(aDisjointEmpty);
        assertTrue(emptyDisjointA);
        assertFalse(aDisjointSelf);
    }

    // ===== symmetricDiff() =====

    /**
     * Verify symmetric difference contains elements appearing in exactly one set.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testSymmetricDiffPartiallyOverlappingSets() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(3, 4, 5, 6);

        // Act
        IntegerSet result = a.symmetricDiff(b);
        IntegerSet reverse = b.symmetricDiff(a);

        // Assert
        assertEquals("[1, 2, 5, 6]", result.toString());
        assertFalse(result.contains(3));
        assertFalse(result.contains(4));
        assertTrue(result.equals(reverse));
        assertEquals("[1, 2, 3, 4]", a.toString());
        assertEquals("[3, 4, 5, 6]", b.toString());
    }

    /**
     * Verify symmetric difference of identical sets is empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffIdenticalSets() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 1, 2);

        // Act
        IntegerSet result = a.symmetricDiff(b);
        IntegerSet selfResult = a.symmetricDiff(a);

        // Assert
        assertTrue(result.isEmpty());
        assertEquals("[]", result.toString());
        assertTrue(selfResult.isEmpty());
        assertEquals("[1, 2, 3]", a.toString());
    }

    /**
     * Verify behavior with an empty set and with disjoint sets.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffEmptyAndDisjointSets() {
        // Arrange
        IntegerSet a = setOf(1, 2);
        IntegerSet empty = new IntegerSet();
        IntegerSet disjoint = setOf(8, 9);

        // Act
        IntegerSet withEmpty = a.symmetricDiff(empty);
        IntegerSet emptyWithA = empty.symmetricDiff(a);
        IntegerSet withDisjoint = a.symmetricDiff(disjoint);

        // Assert
        assertEquals("[1, 2]", withEmpty.toString());
        assertEquals("[1, 2]", emptyWithA.toString());
        assertNotSame(a, withEmpty);
        assertEquals("[1, 2, 8, 9]", withDisjoint.toString());
        assertTrue(withDisjoint.equals(a.union(disjoint)));
    }

    /**
     * Modify the result and verify both input sets remain unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffIndependentResult() {
        // Arrange
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4);

        // Act
        IntegerSet result = a.symmetricDiff(b);
        assertEquals("[1, 2, 4]", result.toString());
        assertNotSame(a, result);
        assertNotSame(b, result);
        result.add(3);
        result.remove(1);
        result.remove(4);

        // Assert
        assertEquals("[2, 3]", result.toString());
        assertEquals("[1, 2, 3]", a.toString());
        assertEquals("[3, 4]", b.toString());
    }

    // ===== isEmpty() =====

    /**
     * Verify a newly constructed set is empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyNewSet() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        boolean empty = set.isEmpty();

        // Assert
        assertTrue(empty);
        assertEquals(0, set.length());
    }

    /**
     * Verify a set with an element is not empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyPopulatedSet() {
        // Arrange
        IntegerSet set = new IntegerSet();
        set.add(0);

        // Act
        boolean empty = set.isEmpty();

        // Assert
        assertFalse(empty);
        assertEquals(1, set.length());
    }

    /**
     * Clear a populated set and verify it is empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyAfterClear() {
        // Arrange
        IntegerSet set = setOf(4, 5, 6);
        assertFalse(set.isEmpty());

        // Act
        set.clear();

        // Assert
        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
    }

    // ===== toString() =====

    /**
     * Verify elements appear in ascending numeric order regardless of insertion order.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringAscendingOrder() {
        // Arrange
        IntegerSet set = setOf(15, -3, 8, 0, -20, 100);

        // Act
        String text = set.toString();

        // Assert - numeric order, not string order (e.g. -20 before -3, 8 before 15)
        assertEquals("[-20, -3, 0, 8, 15, 100]", text);
    }

    /**
     * Verify an empty set formats as [].
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testToStringEmptyFormatting() {
        // Arrange
        IntegerSet set = new IntegerSet();

        // Act
        String text = set.toString();

        // Assert
        assertEquals("[]", text);
    }

    /**
     * Verify comma-space formatting, brackets, and duplicate suppression.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
        // Arrange
        IntegerSet set = setOf(3, 1, 3, 2, 1);
        IntegerSet single = setOf(7, 7);

        // Act
        String text = set.toString();
        String singleText = single.toString();

        // Assert
        assertEquals("[1, 2, 3]", text);
        assertEquals("[7]", singleText);
    }

}
