package leetcode.math_bits.lc_1515_best_position_for_a_service_centre.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1515_BestPositionForAServiceCentre_Approach1}.
 * Problem: Best Position for a Service Centre - https://leetcode.com/problems/best-position-for-a-service-centre/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1515_BestPositionForAServiceCentre_Approach1Test {

    private final Solution1515_BestPositionForAServiceCentre_Approach1 solution = new Solution1515_BestPositionForAServiceCentre_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  positions = [[0,1],[1,0],[1,2],[2,1]]
        // Output: 4.00000
        int[][] positions = new int[][]{{0, 1}, {1, 0}, {1, 2}, {2, 1}};
        double expected = 4.0;

        double actual = solution.getMinDistSum(positions);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  positions = [[1,1],[3,3]]
        // Output: 2.82843
        int[][] positions = new int[][]{{1, 1}, {3, 3}};
        double expected = 2.82843;

        double actual = solution.getMinDistSum(positions);

        assertEquals(expected, actual, 1e-5);
    }
}
