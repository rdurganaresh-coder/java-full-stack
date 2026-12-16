package leetcode.arrays.lc_2012_sum_of_beauty_in_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2012_SumOfBeautyInTheArray_Approach2}.
 * Problem: Sum of Beauty in the Array - https://leetcode.com/problems/sum-of-beauty-in-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2012_SumOfBeautyInTheArray_Approach2Test {

    private final Solution2012_SumOfBeautyInTheArray_Approach2 solution = new Solution2012_SumOfBeautyInTheArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int expected = 2;

        int actual = solution.sumOfBeauties(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,6,4]
        // Output: 1
        int[] nums = new int[]{2, 4, 6, 4};
        int expected = 1;

        int actual = solution.sumOfBeauties(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,1]
        // Output: 0
        int[] nums = new int[]{3, 2, 1};
        int expected = 0;

        int actual = solution.sumOfBeauties(nums);

        assertEquals(expected, actual);
    }
}
