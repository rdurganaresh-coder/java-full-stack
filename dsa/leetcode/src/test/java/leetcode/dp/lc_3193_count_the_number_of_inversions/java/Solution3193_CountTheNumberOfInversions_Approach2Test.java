package leetcode.dp.lc_3193_count_the_number_of_inversions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3193_CountTheNumberOfInversions_Approach2}.
 * Problem: Count the Number of Inversions - https://leetcode.com/problems/count-the-number-of-inversions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3193_CountTheNumberOfInversions_Approach2Test {

    private final Solution3193_CountTheNumberOfInversions_Approach2 solution = new Solution3193_CountTheNumberOfInversions_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, requirements = [[2,2],[0,0]]
        // Output: 2
        int n = 3;
        int[][] requirements = new int[][]{{2, 2}, {0, 0}};
        int expected = 2;

        int actual = solution.numberOfPermutations(n, requirements);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, requirements = [[2,2],[1,1],[0,0]]
        // Output: 1
        int n = 3;
        int[][] requirements = new int[][]{{2, 2}, {1, 1}, {0, 0}};
        int expected = 1;

        int actual = solution.numberOfPermutations(n, requirements);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, requirements = [[0,0],[1,0]]
        // Output: 1
        int n = 2;
        int[][] requirements = new int[][]{{0, 0}, {1, 0}};
        int expected = 1;

        int actual = solution.numberOfPermutations(n, requirements);

        assertEquals(expected, actual);
    }
}
