package leetcode.math_bits.lc_3470_permutations_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3470_PermutationsIv_Approach1}.
 * Problem: Permutations IV - https://leetcode.com/problems/permutations-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3470_PermutationsIv_Approach1Test {

    private final Solution3470_PermutationsIv_Approach1 solution = new Solution3470_PermutationsIv_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, k = 6
        // Output: [3,4,1,2]
        int n = 4;
        long k = 6L;
        int[] expected = new int[]{3, 4, 1, 2};

        int[] actual = solution.permute(n, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 2
        // Output: [3,2,1]
        int n = 3;
        long k = 2L;
        int[] expected = new int[]{3, 2, 1};

        int[] actual = solution.permute(n, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, k = 3
        // Output: []
        int n = 2;
        long k = 3L;
        int[] expected = new int[]{};

        int[] actual = solution.permute(n, k);

        assertArrayEquals(expected, actual);
    }
}
