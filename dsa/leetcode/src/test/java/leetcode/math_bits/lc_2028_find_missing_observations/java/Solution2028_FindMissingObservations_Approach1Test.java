package leetcode.math_bits.lc_2028_find_missing_observations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2028_FindMissingObservations_Approach1}.
 * Problem: Find Missing Observations - https://leetcode.com/problems/find-missing-observations/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2028_FindMissingObservations_Approach1Test {

    private final Solution2028_FindMissingObservations_Approach1 solution = new Solution2028_FindMissingObservations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rolls = [3,2,4,3], mean = 4, n = 2
        // Output: [6,6]
        int[] rolls = new int[]{3, 2, 4, 3};
        int mean = 4;
        int n = 2;
        int[] expected = new int[]{6, 6};

        int[] actual = solution.missingRolls(rolls, mean, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rolls = [1,5,6], mean = 3, n = 4
        // Output: [2,3,2,2]
        int[] rolls = new int[]{1, 5, 6};
        int mean = 3;
        int n = 4;
        int[] expected = new int[]{2, 3, 2, 2};

        int[] actual = solution.missingRolls(rolls, mean, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rolls = [1,2,3,4], mean = 6, n = 4
        // Output: []
        int[] rolls = new int[]{1, 2, 3, 4};
        int mean = 6;
        int n = 4;
        int[] expected = new int[]{};

        int[] actual = solution.missingRolls(rolls, mean, n);

        assertArrayEquals(expected, actual);
    }
}
