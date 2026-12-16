package leetcode.stacks_queues.lc_0853_car_fleet.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0853_CarFleet_Approach2}.
 * Problem: Car Fleet - https://leetcode.com/problems/car-fleet/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0853_CarFleet_Approach2Test {

    private final Solution0853_CarFleet_Approach2 solution = new Solution0853_CarFleet_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 12, position = [10,8,0,5,3], speed = [2,4,1,1,3]
        // Output: 3
        int target = 12;
        int[] position = new int[]{10, 8, 0, 5, 3};
        int[] speed = new int[]{2, 4, 1, 1, 3};
        int expected = 3;

        int actual = solution.carFleet(target, position, speed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 10, position = [3], speed = [3]
        // Output: 1
        int target = 10;
        int[] position = new int[]{3};
        int[] speed = new int[]{3};
        int expected = 1;

        int actual = solution.carFleet(target, position, speed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = 100, position = [0,2,4], speed = [4,2,1]
        // Output: 1
        int target = 100;
        int[] position = new int[]{0, 2, 4};
        int[] speed = new int[]{4, 2, 1};
        int expected = 1;

        int actual = solution.carFleet(target, position, speed);

        assertEquals(expected, actual);
    }
}
