package leetcode.two_pointers.lc_1052_grumpy_bookstore_owner.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1052_GrumpyBookstoreOwner}.
 * Problem: Grumpy Bookstore Owner - https://leetcode.com/problems/grumpy-bookstore-owner/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1052_GrumpyBookstoreOwnerTest {

    private final Solution1052_GrumpyBookstoreOwner solution = new Solution1052_GrumpyBookstoreOwner();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  customers = [1,0,1,2,1,1,7,5], grumpy = [0,1,0,1,0,1,0,1], minutes = 3
        // Output: 16
        int[] customers = new int[]{1, 0, 1, 2, 1, 1, 7, 5};
        int[] grumpy = new int[]{0, 1, 0, 1, 0, 1, 0, 1};
        int minutes = 3;
        int expected = 16;

        int actual = solution.maxSatisfied(customers, grumpy, minutes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  customers = [1], grumpy = [0], minutes = 1
        // Output: 1
        int[] customers = new int[]{1};
        int[] grumpy = new int[]{0};
        int minutes = 1;
        int expected = 1;

        int actual = solution.maxSatisfied(customers, grumpy, minutes);

        assertEquals(expected, actual);
    }
}
