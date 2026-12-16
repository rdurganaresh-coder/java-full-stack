package leetcode.binary_search.lc_2779_maximum_beauty_of_an_array_after_applying_operation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2}.
 * Problem: Maximum Beauty of an Array After Applying Operation - https://leetcode.com/problems/maximum-beauty-of-an-array-after-applying-operation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2Test {

    private final Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2 solution = new Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,6,1,2], k = 2
        // Output: 3
        int[] nums = new int[]{4, 6, 1, 2};
        int k = 2;
        int expected = 3;

        int actual = solution.maximumBeauty(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1], k = 10
        // Output: 4
        int[] nums = new int[]{1, 1, 1, 1};
        int k = 10;
        int expected = 4;

        int actual = solution.maximumBeauty(nums, k);

        assertEquals(expected, actual);
    }
}
