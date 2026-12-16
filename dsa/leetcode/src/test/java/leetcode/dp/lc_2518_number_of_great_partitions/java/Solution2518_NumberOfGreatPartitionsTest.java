package leetcode.dp.lc_2518_number_of_great_partitions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2518_NumberOfGreatPartitions}.
 * Problem: Number of Great Partitions - https://leetcode.com/problems/number-of-great-partitions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2518_NumberOfGreatPartitionsTest {

    private final Solution2518_NumberOfGreatPartitions solution = new Solution2518_NumberOfGreatPartitions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4], k = 4
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 4;
        int expected = 6;

        int actual = solution.countPartitions(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,3], k = 4
        // Output: 0
        int[] nums = new int[]{3, 3, 3};
        int k = 4;
        int expected = 0;

        int actual = solution.countPartitions(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [6,6], k = 2
        // Output: 2
        int[] nums = new int[]{6, 6};
        int k = 2;
        int expected = 2;

        int actual = solution.countPartitions(nums, k);

        assertEquals(expected, actual);
    }
}
