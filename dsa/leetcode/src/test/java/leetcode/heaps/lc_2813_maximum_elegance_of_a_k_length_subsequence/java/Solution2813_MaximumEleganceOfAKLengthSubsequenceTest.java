package leetcode.heaps.lc_2813_maximum_elegance_of_a_k_length_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2813_MaximumEleganceOfAKLengthSubsequence}.
 * Problem: Maximum Elegance of a K-Length Subsequence - https://leetcode.com/problems/maximum-elegance-of-a-k-length-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2813_MaximumEleganceOfAKLengthSubsequenceTest {

    private final Solution2813_MaximumEleganceOfAKLengthSubsequence solution = new Solution2813_MaximumEleganceOfAKLengthSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  items = [[3,2],[5,1],[10,1]], k = 2
        // Output: 17
        int[][] items = new int[][]{{3, 2}, {5, 1}, {10, 1}};
        int k = 2;
        long expected = 17L;

        long actual = solution.findMaximumElegance(items, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  items = [[3,1],[3,1],[2,2],[5,3]], k = 3
        // Output: 19
        int[][] items = new int[][]{{3, 1}, {3, 1}, {2, 2}, {5, 3}};
        int k = 3;
        long expected = 19L;

        long actual = solution.findMaximumElegance(items, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  items = [[1,1],[2,1],[3,1]], k = 3
        // Output: 7
        int[][] items = new int[][]{{1, 1}, {2, 1}, {3, 1}};
        int k = 3;
        long expected = 7L;

        long actual = solution.findMaximumElegance(items, k);

        assertEquals(expected, actual);
    }
}
