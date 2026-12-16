package leetcode.arrays.lc_1913_maximum_product_difference_between_two_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3}.
 * Problem: Maximum Product Difference Between Two Pairs - https://leetcode.com/problems/maximum-product-difference-between-two-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3Test {

    private final Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3 solution = new Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,6,2,7,4]
        // Output: 34
        int[] nums = new int[]{5, 6, 2, 7, 4};
        int expected = 34;

        int actual = solution.maxProductDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,2,5,9,7,4,8]
        // Output: 64
        int[] nums = new int[]{4, 2, 5, 9, 7, 4, 8};
        int expected = 64;

        int actual = solution.maxProductDifference(nums);

        assertEquals(expected, actual);
    }
}
