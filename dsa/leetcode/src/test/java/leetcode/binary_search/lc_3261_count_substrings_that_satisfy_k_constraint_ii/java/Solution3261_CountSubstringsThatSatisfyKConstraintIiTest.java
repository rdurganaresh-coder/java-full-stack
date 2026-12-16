package leetcode.binary_search.lc_3261_count_substrings_that_satisfy_k_constraint_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3261_CountSubstringsThatSatisfyKConstraintIi}.
 * Problem: Count Substrings That Satisfy K-Constraint II - https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3261_CountSubstringsThatSatisfyKConstraintIiTest {

    private final Solution3261_CountSubstringsThatSatisfyKConstraintIi solution = new Solution3261_CountSubstringsThatSatisfyKConstraintIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0001111", k = 2, queries = [[0,6]]
        // Output: [26]
        String s = "0001111";
        int k = 2;
        int[][] queries = new int[][]{{0, 6}};
        long[] expected = new long[]{26L};

        long[] actual = solution.countKConstraintSubstrings(s, k, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "010101", k = 1, queries = [[0,5],[1,4],[2,3]]
        // Output: [15,9,3]
        String s = "010101";
        int k = 1;
        int[][] queries = new int[][]{{0, 5}, {1, 4}, {2, 3}};
        long[] expected = new long[]{15L, 9L, 3L};

        long[] actual = solution.countKConstraintSubstrings(s, k, queries);

        assertArrayEquals(expected, actual);
    }
}
