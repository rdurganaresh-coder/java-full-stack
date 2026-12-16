package leetcode.two_pointers.lc_0992_subarrays_with_k_different_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0992_SubarraysWithKDifferentIntegers_Approach1}.
 * Problem: Subarrays with K Different Integers - https://leetcode.com/problems/subarrays-with-k-different-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0992_SubarraysWithKDifferentIntegers_Approach1Test {

    private final Solution0992_SubarraysWithKDifferentIntegers_Approach1 solution = new Solution0992_SubarraysWithKDifferentIntegers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,2,3], k = 2
        // Output: 7
        int[] nums = new int[]{1, 2, 1, 2, 3};
        int k = 2;
        int expected = 7;

        int actual = solution.subarraysWithKDistinct(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,3,4], k = 3
        // Output: 3
        int[] nums = new int[]{1, 2, 1, 3, 4};
        int k = 3;
        int expected = 3;

        int actual = solution.subarraysWithKDistinct(nums, k);

        assertEquals(expected, actual);
    }
}
