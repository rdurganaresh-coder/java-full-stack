package leetcode.dp.lc_3130_find_all_possible_stable_binary_arrays_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2}.
 * Problem: Find All Possible Stable Binary Arrays II - https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2Test {

    private final Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2 solution = new Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  zero = 1, one = 1, limit = 2
        // Output: 2
        int zero = 1;
        int one = 1;
        int limit = 2;
        int expected = 2;

        int actual = solution.numberOfStableArrays(zero, one, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  zero = 1, one = 2, limit = 1
        // Output: 1
        int zero = 1;
        int one = 2;
        int limit = 1;
        int expected = 1;

        int actual = solution.numberOfStableArrays(zero, one, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  zero = 3, one = 3, limit = 2
        // Output: 14
        int zero = 3;
        int one = 3;
        int limit = 2;
        int expected = 14;

        int actual = solution.numberOfStableArrays(zero, one, limit);

        assertEquals(expected, actual);
    }
}
