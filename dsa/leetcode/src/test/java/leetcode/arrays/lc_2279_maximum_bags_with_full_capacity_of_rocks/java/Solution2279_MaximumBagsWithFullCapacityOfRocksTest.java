package leetcode.arrays.lc_2279_maximum_bags_with_full_capacity_of_rocks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2279_MaximumBagsWithFullCapacityOfRocks}.
 * Problem: Maximum Bags With Full Capacity of Rocks - https://leetcode.com/problems/maximum-bags-with-full-capacity-of-rocks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2279_MaximumBagsWithFullCapacityOfRocksTest {

    private final Solution2279_MaximumBagsWithFullCapacityOfRocks solution = new Solution2279_MaximumBagsWithFullCapacityOfRocks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  capacity = [2,3,4,5], rocks = [1,2,4,4], additionalRocks = 2
        // Output: 3
        int[] capacity = new int[]{2, 3, 4, 5};
        int[] rocks = new int[]{1, 2, 4, 4};
        int additionalRocks = 2;
        int expected = 3;

        int actual = solution.maximumBags(capacity, rocks, additionalRocks);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  capacity = [10,2,2], rocks = [2,2,0], additionalRocks = 100
        // Output: 3
        int[] capacity = new int[]{10, 2, 2};
        int[] rocks = new int[]{2, 2, 0};
        int additionalRocks = 100;
        int expected = 3;

        int actual = solution.maximumBags(capacity, rocks, additionalRocks);

        assertEquals(expected, actual);
    }
}
