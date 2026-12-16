package leetcode.arrays.lc_1497_check_if_array_pairs_are_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2}.
 * Problem: Check If Array Pairs Are Divisible by k - https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2Test {

    private final Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2 solution = new Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,4,5,10,6,7,8,9], k = 5
        // Output: true
        int[] arr = new int[]{1, 2, 3, 4, 5, 10, 6, 7, 8, 9};
        int k = 5;
        boolean expected = true;

        boolean actual = solution.canArrange(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,3,4,5,6], k = 7
        // Output: true
        int[] arr = new int[]{1, 2, 3, 4, 5, 6};
        int k = 7;
        boolean expected = true;

        boolean actual = solution.canArrange(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,3,4,5,6], k = 10
        // Output: false
        int[] arr = new int[]{1, 2, 3, 4, 5, 6};
        int k = 10;
        boolean expected = false;

        boolean actual = solution.canArrange(arr, k);

        assertEquals(expected, actual);
    }
}
