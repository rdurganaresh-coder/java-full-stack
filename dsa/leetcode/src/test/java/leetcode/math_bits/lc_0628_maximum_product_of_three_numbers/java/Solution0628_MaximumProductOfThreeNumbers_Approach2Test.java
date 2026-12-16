package leetcode.math_bits.lc_0628_maximum_product_of_three_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0628_MaximumProductOfThreeNumbers_Approach2}.
 * Problem: Maximum Product of Three Numbers - https://leetcode.com/problems/maximum-product-of-three-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0628_MaximumProductOfThreeNumbers_Approach2Test {

    private final Solution0628_MaximumProductOfThreeNumbers_Approach2 solution = new Solution0628_MaximumProductOfThreeNumbers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,-3]
        // Output: -6
        int[] nums = new int[]{1, 2, -3};
        int expected = -6;

        int actual = solution.maximumProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 24
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 24;

        int actual = solution.maximumProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,-2,-3]
        // Output: -6
        int[] nums = new int[]{-1, -2, -3};
        int expected = -6;

        int actual = solution.maximumProduct(nums);

        assertEquals(expected, actual);
    }
}
