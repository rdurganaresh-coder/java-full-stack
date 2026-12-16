package leetcode.heaps.lc_2233_maximum_product_after_k_increments.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2233_MaximumProductAfterKIncrements}.
 * Problem: Maximum Product After K Increments - https://leetcode.com/problems/maximum-product-after-k-increments/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2233_MaximumProductAfterKIncrementsTest {

    private final Solution2233_MaximumProductAfterKIncrements solution = new Solution2233_MaximumProductAfterKIncrements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,4], k = 5
        // Output: 20
        int[] nums = new int[]{0, 4};
        int k = 5;
        int expected = 20;

        int actual = solution.maximumProduct(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,3,3,2], k = 2
        // Output: 216
        int[] nums = new int[]{6, 3, 3, 2};
        int k = 2;
        int expected = 216;

        int actual = solution.maximumProduct(nums, k);

        assertEquals(expected, actual);
    }
}
