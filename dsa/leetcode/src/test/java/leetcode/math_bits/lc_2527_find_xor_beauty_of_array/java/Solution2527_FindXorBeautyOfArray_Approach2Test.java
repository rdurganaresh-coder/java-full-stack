package leetcode.math_bits.lc_2527_find_xor_beauty_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2527_FindXorBeautyOfArray_Approach2}.
 * Problem: Find Xor-Beauty of Array - https://leetcode.com/problems/find-xor-beauty-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2527_FindXorBeautyOfArray_Approach2Test {

    private final Solution2527_FindXorBeautyOfArray_Approach2 solution = new Solution2527_FindXorBeautyOfArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4]
        // Output: 5
        int[] nums = new int[]{1, 4};
        int expected = 5;

        int actual = solution.xorBeauty(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [15,45,20,2,34,35,5,44,32,30]
        // Output: 34
        int[] nums = new int[]{15, 45, 20, 2, 34, 35, 5, 44, 32, 30};
        int expected = 34;

        int actual = solution.xorBeauty(nums);

        assertEquals(expected, actual);
    }
}
