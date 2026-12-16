package leetcode.arrays.lc_1029_two_city_scheduling.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1029_TwoCityScheduling_Approach1}.
 * Problem: Two City Scheduling - https://leetcode.com/problems/two-city-scheduling/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1029_TwoCityScheduling_Approach1Test {

    private final Solution1029_TwoCityScheduling_Approach1 solution = new Solution1029_TwoCityScheduling_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  costs = [[10,20],[30,200],[400,50],[30,20]]
        // Output: 110
        int[][] costs = new int[][]{{10, 20}, {30, 200}, {400, 50}, {30, 20}};
        int expected = 110;

        int actual = solution.twoCitySchedCost(costs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  costs = [[259,770],[448,54],[926,667],[184,139],[840,118],[577,469]]
        // Output: 1859
        int[][] costs = new int[][]{{259, 770}, {448, 54}, {926, 667}, {184, 139}, {840, 118}, {577, 469}};
        int expected = 1859;

        int actual = solution.twoCitySchedCost(costs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  costs = [[515,563],[451,713],[537,709],[343,819],[855,779],[457,60],[650,359],[631,42]]
        // Output: 3086
        int[][] costs = new int[][]{{515, 563}, {451, 713}, {537, 709}, {343, 819}, {855, 779}, {457, 60}, {650, 359}, {631, 42}};
        int expected = 3086;

        int actual = solution.twoCitySchedCost(costs);

        assertEquals(expected, actual);
    }
}
