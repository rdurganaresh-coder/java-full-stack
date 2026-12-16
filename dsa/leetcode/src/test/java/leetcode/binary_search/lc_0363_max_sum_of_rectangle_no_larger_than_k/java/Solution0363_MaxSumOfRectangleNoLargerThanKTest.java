package leetcode.binary_search.lc_0363_max_sum_of_rectangle_no_larger_than_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0363_MaxSumOfRectangleNoLargerThanK}.
 * Problem: Max Sum of Rectangle No Larger Than K - https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0363_MaxSumOfRectangleNoLargerThanKTest {

    private final Solution0363_MaxSumOfRectangleNoLargerThanK solution = new Solution0363_MaxSumOfRectangleNoLargerThanK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,0,1],[0,-2,3]], k = 2
        // Output: 2
        int[][] matrix = new int[][]{{1, 0, 1}, {0, -2, 3}};
        int k = 2;
        int expected = 2;

        int actual = solution.maxSumSubmatrix(matrix, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[2,2,-1]], k = 3
        // Output: 3
        int[][] matrix = new int[][]{{2, 2, -1}};
        int k = 3;
        int expected = 3;

        int actual = solution.maxSumSubmatrix(matrix, k);

        assertEquals(expected, actual);
    }
}
