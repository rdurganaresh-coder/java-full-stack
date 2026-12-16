package leetcode.dp.lc_0898_bitwise_ors_of_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0898_BitwiseOrsOfSubarrays_Approach2}.
 * Problem: Bitwise ORs of Subarrays - https://leetcode.com/problems/bitwise-ors-of-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0898_BitwiseOrsOfSubarrays_Approach2Test {

    private final Solution0898_BitwiseOrsOfSubarrays_Approach2 solution = new Solution0898_BitwiseOrsOfSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [0]
        // Output: 1
        int[] arr = new int[]{0};
        int expected = 1;

        int actual = solution.subarrayBitwiseORs(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,2]
        // Output: 3
        int[] arr = new int[]{1, 1, 2};
        int expected = 3;

        int actual = solution.subarrayBitwiseORs(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,4]
        // Output: 6
        int[] arr = new int[]{1, 2, 4};
        int expected = 6;

        int actual = solution.subarrayBitwiseORs(arr);

        assertEquals(expected, actual);
    }
}
