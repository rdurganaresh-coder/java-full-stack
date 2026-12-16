package leetcode.math_bits.lc_2249_count_lattice_points_inside_a_circle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2249_CountLatticePointsInsideACircle_Approach1}.
 * Problem: Count Lattice Points Inside a Circle - https://leetcode.com/problems/count-lattice-points-inside-a-circle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2249_CountLatticePointsInsideACircle_Approach1Test {

    private final Solution2249_CountLatticePointsInsideACircle_Approach1 solution = new Solution2249_CountLatticePointsInsideACircle_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  circles = [[2,2,1]]
        // Output: 5
        int[][] circles = new int[][]{{2, 2, 1}};
        int expected = 5;

        int actual = solution.countLatticePoints(circles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  circles = [[2,2,2],[3,4,1]]
        // Output: 16
        int[][] circles = new int[][]{{2, 2, 2}, {3, 4, 1}};
        int expected = 16;

        int actual = solution.countLatticePoints(circles);

        assertEquals(expected, actual);
    }
}
