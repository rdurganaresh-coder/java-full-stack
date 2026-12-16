package leetcode.arrays.lc_2079_watering_plants.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2079_WateringPlants}.
 * Problem: Watering Plants - https://leetcode.com/problems/watering-plants/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2079_WateringPlantsTest {

    private final Solution2079_WateringPlants solution = new Solution2079_WateringPlants();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  plants = [2,2,3,3], capacity = 5
        // Output: 14
        int[] plants = new int[]{2, 2, 3, 3};
        int capacity = 5;
        int expected = 14;

        int actual = solution.wateringPlants(plants, capacity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  plants = [1,1,1,4,2,3], capacity = 4
        // Output: 30
        int[] plants = new int[]{1, 1, 1, 4, 2, 3};
        int capacity = 4;
        int expected = 30;

        int actual = solution.wateringPlants(plants, capacity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  plants = [7,7,7,7,7,7,7], capacity = 8
        // Output: 49
        int[] plants = new int[]{7, 7, 7, 7, 7, 7, 7};
        int capacity = 8;
        int expected = 49;

        int actual = solution.wateringPlants(plants, capacity);

        assertEquals(expected, actual);
    }
}
