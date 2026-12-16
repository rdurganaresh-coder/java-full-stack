package leetcode.arrays.lc_0041_first_missing_positive.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0041_FirstMissingPositive_Approach1}.
 * Problem: First Missing Positive - https://leetcode.com/problems/first-missing-positive/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0041_FirstMissingPositive_Approach1Test {

    private final Solution0041_FirstMissingPositive_Approach1 solution = new Solution0041_FirstMissingPositive_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,0]
        // Output: 3
        int[] nums = new int[]{1, 2, 0};
        int expected = 3;

        int actual = solution.firstMissingPositive(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,-1,1]
        // Output: 2
        int[] nums = new int[]{3, 4, -1, 1};
        int expected = 2;

        int actual = solution.firstMissingPositive(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,8,9,11,12]
        // Output: 1
        int[] nums = new int[]{7, 8, 9, 11, 12};
        int expected = 1;

        int actual = solution.firstMissingPositive(nums);

        assertEquals(expected, actual);
    }
}
