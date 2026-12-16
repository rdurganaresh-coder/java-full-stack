package leetcode.arrays.lc_1982_find_array_given_subset_sums.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1982_FindArrayGivenSubsetSums}.
 * Problem: Find Array Given Subset Sums - https://leetcode.com/problems/find-array-given-subset-sums/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1982_FindArrayGivenSubsetSumsTest {

    private final Solution1982_FindArrayGivenSubsetSums solution = new Solution1982_FindArrayGivenSubsetSums();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, sums = [-3,-2,-1,0,0,1,2,3]
        // Output: [1,2,-3]
        int n = 3;
        int[] sums = new int[]{-3, -2, -1, 0, 0, 1, 2, 3};
        int[] expected = new int[]{1, 2, -3};

        int[] actual = solution.recoverArray(n, sums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, sums = [0,0,0,0]
        // Output: [0,0]
        int n = 2;
        int[] sums = new int[]{0, 0, 0, 0};
        int[] expected = new int[]{0, 0};

        int[] actual = solution.recoverArray(n, sums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, sums = [0,0,5,5,4,-1,4,9,9,-1,4,3,4,8,3,8]
        // Output: [0,-1,4,5]
        int n = 4;
        int[] sums = new int[]{0, 0, 5, 5, 4, -1, 4, 9, 9, -1, 4, 3, 4, 8, 3, 8};
        int[] expected = new int[]{0, -1, 4, 5};

        int[] actual = solution.recoverArray(n, sums);

        assertArrayEquals(expected, actual);
    }
}
