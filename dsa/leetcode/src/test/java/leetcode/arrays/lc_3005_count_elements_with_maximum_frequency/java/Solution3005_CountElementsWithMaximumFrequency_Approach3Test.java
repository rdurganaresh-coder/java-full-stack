package leetcode.arrays.lc_3005_count_elements_with_maximum_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3005_CountElementsWithMaximumFrequency_Approach3}.
 * Problem: Count Elements With Maximum Frequency - https://leetcode.com/problems/count-elements-with-maximum-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3005_CountElementsWithMaximumFrequency_Approach3Test {

    private final Solution3005_CountElementsWithMaximumFrequency_Approach3 solution = new Solution3005_CountElementsWithMaximumFrequency_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,3,1,4]
        // Output: 4
        int[] nums = new int[]{1, 2, 2, 3, 1, 4};
        int expected = 4;

        int actual = solution.maxFrequencyElements(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 5
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int expected = 5;

        int actual = solution.maxFrequencyElements(nums);

        assertEquals(expected, actual);
    }
}
