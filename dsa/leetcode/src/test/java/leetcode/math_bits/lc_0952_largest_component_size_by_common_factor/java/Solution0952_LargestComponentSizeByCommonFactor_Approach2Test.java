package leetcode.math_bits.lc_0952_largest_component_size_by_common_factor.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0952_LargestComponentSizeByCommonFactor_Approach2}.
 * Problem: Largest Component Size by Common Factor - https://leetcode.com/problems/largest-component-size-by-common-factor/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0952_LargestComponentSizeByCommonFactor_Approach2Test {

    private final Solution0952_LargestComponentSizeByCommonFactor_Approach2 solution = new Solution0952_LargestComponentSizeByCommonFactor_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,6,15,35]
        // Output: 4
        int[] nums = new int[]{4, 6, 15, 35};
        int expected = 4;

        int actual = solution.largestComponentSize(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [20,50,9,63]
        // Output: 2
        int[] nums = new int[]{20, 50, 9, 63};
        int expected = 2;

        int actual = solution.largestComponentSize(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,3,6,7,4,12,21,39]
        // Output: 8
        int[] nums = new int[]{2, 3, 6, 7, 4, 12, 21, 39};
        int expected = 8;

        int actual = solution.largestComponentSize(nums);

        assertEquals(expected, actual);
    }
}
