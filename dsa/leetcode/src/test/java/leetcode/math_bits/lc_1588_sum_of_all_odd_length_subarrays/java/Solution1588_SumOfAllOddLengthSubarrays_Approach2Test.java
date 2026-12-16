package leetcode.math_bits.lc_1588_sum_of_all_odd_length_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1588_SumOfAllOddLengthSubarrays_Approach2}.
 * Problem: Sum of All Odd Length Subarrays - https://leetcode.com/problems/sum-of-all-odd-length-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1588_SumOfAllOddLengthSubarrays_Approach2Test {

    private final Solution1588_SumOfAllOddLengthSubarrays_Approach2 solution = new Solution1588_SumOfAllOddLengthSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,4,2,5,3]
        // Output: 58
        int[] arr = new int[]{1, 4, 2, 5, 3};
        int expected = 58;

        int actual = solution.sumOddLengthSubarrays(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2]
        // Output: 3
        int[] arr = new int[]{1, 2};
        int expected = 3;

        int actual = solution.sumOddLengthSubarrays(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [10,11,12]
        // Output: 66
        int[] arr = new int[]{10, 11, 12};
        int expected = 66;

        int actual = solution.sumOddLengthSubarrays(arr);

        assertEquals(expected, actual);
    }
}
