package leetcode.two_pointers.lc_2105_watering_plants_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2105_WateringPlantsIi}.
 * Problem: Watering Plants II - https://leetcode.com/problems/watering-plants-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2105_WateringPlantsIiTest {

    private final Solution2105_WateringPlantsIi solution = new Solution2105_WateringPlantsIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  plants = [2,2,3,3], capacityA = 5, capacityB = 5
        // Output: 1
        int[] plants = new int[]{2, 2, 3, 3};
        int capacityA = 5;
        int capacityB = 5;
        int expected = 1;

        int actual = solution.minimumRefill(plants, capacityA, capacityB);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  plants = [2,2,3,3], capacityA = 3, capacityB = 4
        // Output: 2
        int[] plants = new int[]{2, 2, 3, 3};
        int capacityA = 3;
        int capacityB = 4;
        int expected = 2;

        int actual = solution.minimumRefill(plants, capacityA, capacityB);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  plants = [5], capacityA = 10, capacityB = 8
        // Output: 0
        int[] plants = new int[]{5};
        int capacityA = 10;
        int capacityB = 8;
        int expected = 0;

        int actual = solution.minimumRefill(plants, capacityA, capacityB);

        assertEquals(expected, actual);
    }
}
