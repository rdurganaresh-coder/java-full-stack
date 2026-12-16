package leetcode.binary_search.lc_0475_heaters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0475_Heaters_Approach2}.
 * Problem: Heaters - https://leetcode.com/problems/heaters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0475_Heaters_Approach2Test {

    private final Solution0475_Heaters_Approach2 solution = new Solution0475_Heaters_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  houses = [1,2,3], heaters = [2]
        // Output: 1
        int[] houses = new int[]{1, 2, 3};
        int[] heaters = new int[]{2};
        int expected = 1;

        int actual = solution.findRadius(houses, heaters);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  houses = [1,2,3,4], heaters = [1,4]
        // Output: 1
        int[] houses = new int[]{1, 2, 3, 4};
        int[] heaters = new int[]{1, 4};
        int expected = 1;

        int actual = solution.findRadius(houses, heaters);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  houses = [1,5], heaters = [2]
        // Output: 3
        int[] houses = new int[]{1, 5};
        int[] heaters = new int[]{2};
        int expected = 3;

        int actual = solution.findRadius(houses, heaters);

        assertEquals(expected, actual);
    }
}
