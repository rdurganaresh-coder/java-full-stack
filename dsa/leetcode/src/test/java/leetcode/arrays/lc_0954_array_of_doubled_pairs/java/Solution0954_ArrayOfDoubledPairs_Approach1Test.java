package leetcode.arrays.lc_0954_array_of_doubled_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0954_ArrayOfDoubledPairs_Approach1}.
 * Problem: Array of Doubled Pairs - https://leetcode.com/problems/array-of-doubled-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0954_ArrayOfDoubledPairs_Approach1Test {

    private final Solution0954_ArrayOfDoubledPairs_Approach1 solution = new Solution0954_ArrayOfDoubledPairs_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,1,3,6]
        // Output: false
        int[] A = new int[]{3, 1, 3, 6};
        boolean expected = false;

        boolean actual = solution.canReorderDoubled(A);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,1,2,6]
        // Output: false
        int[] A = new int[]{2, 1, 2, 6};
        boolean expected = false;

        boolean actual = solution.canReorderDoubled(A);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [4,-2,2,-4]
        // Output: true
        int[] A = new int[]{4, -2, 2, -4};
        boolean expected = true;

        boolean actual = solution.canReorderDoubled(A);

        assertEquals(expected, actual);
    }
}
