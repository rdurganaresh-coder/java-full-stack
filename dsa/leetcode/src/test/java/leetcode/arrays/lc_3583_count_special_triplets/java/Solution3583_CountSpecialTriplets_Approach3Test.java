package leetcode.arrays.lc_3583_count_special_triplets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3583_CountSpecialTriplets_Approach3}.
 * Problem: Count Special Triplets - https://leetcode.com/problems/count-special-triplets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3583_CountSpecialTriplets_Approach3Test {

    private final Solution3583_CountSpecialTriplets_Approach3 solution = new Solution3583_CountSpecialTriplets_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,3,6]
        // Output: 1
        int[] nums = new int[]{6, 3, 6};
        int expected = 1;

        int actual = solution.specialTriplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,0,0]
        // Output: 1
        int[] nums = new int[]{0, 1, 0, 0};
        int expected = 1;

        int actual = solution.specialTriplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [8,4,2,8,4]
        // Output: 2
        int[] nums = new int[]{8, 4, 2, 8, 4};
        int expected = 2;

        int actual = solution.specialTriplets(nums);

        assertEquals(expected, actual);
    }
}
