package leetcode.arrays.lc_3371_identify_the_largest_outlier_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2}.
 * Problem: Identify the Largest Outlier in an Array - https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2Test {

    private final Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2 solution = new Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,5,10]
        // Output: 10
        int[] nums = new int[]{2, 3, 5, 10};
        int expected = 10;

        int actual = solution.getLargestOutlier(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-2,-1,-3,-6,4]
        // Output: 4
        int[] nums = new int[]{-2, -1, -3, -6, 4};
        int expected = 4;

        int actual = solution.getLargestOutlier(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,1,1,5,5]
        // Output: 5
        int[] nums = new int[]{1, 1, 1, 1, 1, 5, 5};
        int expected = 5;

        int actual = solution.getLargestOutlier(nums);

        assertEquals(expected, actual);
    }
}
