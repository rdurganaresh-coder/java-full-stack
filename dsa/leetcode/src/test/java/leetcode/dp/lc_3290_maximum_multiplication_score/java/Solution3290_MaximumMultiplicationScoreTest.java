package leetcode.dp.lc_3290_maximum_multiplication_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3290_MaximumMultiplicationScore}.
 * Problem: Maximum Multiplication Score - https://leetcode.com/problems/maximum-multiplication-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3290_MaximumMultiplicationScoreTest {

    private final Solution3290_MaximumMultiplicationScore solution = new Solution3290_MaximumMultiplicationScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = [3,2,5,6], b = [2,-6,4,-5,-3,2,-7]
        // Output: 26
        int[] a = new int[]{3, 2, 5, 6};
        int[] b = new int[]{2, -6, 4, -5, -3, 2, -7};
        long expected = 26L;

        long actual = solution.maxScore(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = [-1,4,5,-2], b = [-5,-1,-3,-2,-4]
        // Output: -1
        int[] a = new int[]{-1, 4, 5, -2};
        int[] b = new int[]{-5, -1, -3, -2, -4};
        long expected = -1L;

        long actual = solution.maxScore(a, b);

        assertEquals(expected, actual);
    }
}
