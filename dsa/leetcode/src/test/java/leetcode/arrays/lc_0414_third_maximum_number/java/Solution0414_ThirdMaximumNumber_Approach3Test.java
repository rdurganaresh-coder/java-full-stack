package leetcode.arrays.lc_0414_third_maximum_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0414_ThirdMaximumNumber_Approach3}.
 * Problem: Third Maximum Number - https://leetcode.com/problems/third-maximum-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0414_ThirdMaximumNumber_Approach3Test {

    private final Solution0414_ThirdMaximumNumber_Approach3 solution = new Solution0414_ThirdMaximumNumber_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,1]
        // Output: 1
        int[] nums = new int[]{3, 2, 1};
        int expected = 1;

        int actual = solution.thirdMax(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2]
        // Output: 2
        int[] nums = new int[]{1, 2};
        int expected = 2;

        int actual = solution.thirdMax(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2,3,1]
        // Output: 1
        int[] nums = new int[]{2, 2, 3, 1};
        int expected = 1;

        int actual = solution.thirdMax(nums);

        assertEquals(expected, actual);
    }
}
