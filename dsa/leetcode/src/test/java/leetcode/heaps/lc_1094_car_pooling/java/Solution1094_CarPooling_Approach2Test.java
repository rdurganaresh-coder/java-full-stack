package leetcode.heaps.lc_1094_car_pooling.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1094_CarPooling_Approach2}.
 * Problem: Car Pooling - https://leetcode.com/problems/car-pooling/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1094_CarPooling_Approach2Test {

    private final Solution1094_CarPooling_Approach2 solution = new Solution1094_CarPooling_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  trips = [[2,1,5],[3,3,7]], capacity = 4
        // Output: false
        int[][] trips = new int[][]{{2, 1, 5}, {3, 3, 7}};
        int capacity = 4;
        boolean expected = false;

        boolean actual = solution.carPooling(trips, capacity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  trips = [[2,1,5],[3,3,7]], capacity = 5
        // Output: true
        int[][] trips = new int[][]{{2, 1, 5}, {3, 3, 7}};
        int capacity = 5;
        boolean expected = true;

        boolean actual = solution.carPooling(trips, capacity);

        assertEquals(expected, actual);
    }
}
