package leetcode.arrays.lc_2763_sum_of_imbalance_numbers_of_all_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2763_SumOfImbalanceNumbersOfAllSubarrays}.
 * Problem: Sum of Imbalance Numbers of All Subarrays - https://leetcode.com/problems/sum-of-imbalance-numbers-of-all-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2763_SumOfImbalanceNumbersOfAllSubarraysTest {

    private final Solution2763_SumOfImbalanceNumbersOfAllSubarrays solution = new Solution2763_SumOfImbalanceNumbersOfAllSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,1,4]
        // Output: 3
        int[] nums = new int[]{2, 3, 1, 4};
        int expected = 3;

        int actual = solution.sumImbalanceNumbers(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,3,3,5]
        // Output: 8
        int[] nums = new int[]{1, 3, 3, 3, 5};
        int expected = 8;

        int actual = solution.sumImbalanceNumbers(nums);

        assertEquals(expected, actual);
    }
}
