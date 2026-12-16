package leetcode.math_bits.lc_1835_find_xor_sum_of_all_pairs_bitwise_and.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1835_FindXorSumOfAllPairsBitwiseAnd}.
 * Problem: Find XOR Sum of All Pairs Bitwise AND - https://leetcode.com/problems/find-xor-sum-of-all-pairs-bitwise-and/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1835_FindXorSumOfAllPairsBitwiseAndTest {

    private final Solution1835_FindXorSumOfAllPairsBitwiseAnd solution = new Solution1835_FindXorSumOfAllPairsBitwiseAnd();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [1,2,3], arr2 = [6,5]
        // Output: 0
        int[] arr1 = new int[]{1, 2, 3};
        int[] arr2 = new int[]{6, 5};
        int expected = 0;

        int actual = solution.getXORSum(arr1, arr2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [12], arr2 = [4]
        // Output: 4
        int[] arr1 = new int[]{12};
        int[] arr2 = new int[]{4};
        int expected = 4;

        int actual = solution.getXORSum(arr1, arr2);

        assertEquals(expected, actual);
    }
}
