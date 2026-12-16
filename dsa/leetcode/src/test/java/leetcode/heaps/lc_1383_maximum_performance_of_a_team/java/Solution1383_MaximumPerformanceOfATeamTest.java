package leetcode.heaps.lc_1383_maximum_performance_of_a_team.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1383_MaximumPerformanceOfATeam}.
 * Problem: Maximum Performance of a Team - https://leetcode.com/problems/maximum-performance-of-a-team/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1383_MaximumPerformanceOfATeamTest {

    private final Solution1383_MaximumPerformanceOfATeam solution = new Solution1383_MaximumPerformanceOfATeam();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 2
        // Output: 60
        int n = 6;
        int[] speed = new int[]{2, 10, 3, 1, 5, 8};
        int[] efficiency = new int[]{5, 4, 3, 9, 7, 2};
        int k = 2;
        int expected = 60;

        int actual = solution.maxPerformance(n, speed, efficiency, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 3
        // Output: 68
        int n = 6;
        int[] speed = new int[]{2, 10, 3, 1, 5, 8};
        int[] efficiency = new int[]{5, 4, 3, 9, 7, 2};
        int k = 3;
        int expected = 68;

        int actual = solution.maxPerformance(n, speed, efficiency, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 4
        // Output: 72
        int n = 6;
        int[] speed = new int[]{2, 10, 3, 1, 5, 8};
        int[] efficiency = new int[]{5, 4, 3, 9, 7, 2};
        int k = 4;
        int expected = 72;

        int actual = solution.maxPerformance(n, speed, efficiency, k);

        assertEquals(expected, actual);
    }
}
