package leetcode.binary_search.lc_1862_sum_of_floored_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1862_SumOfFlooredPairs_Approach2}.
 * Problem: Sum of Floored Pairs - https://leetcode.com/problems/sum-of-floored-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1862_SumOfFlooredPairs_Approach2Test {

    private final Solution1862_SumOfFlooredPairs_Approach2 solution = new Solution1862_SumOfFlooredPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,9]
        // Output: 10
        int[] arr = new int[]{2, 5, 9};
        int expected = 10;

        int actual = solution.sumOfFlooredPairs(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,7,7,7,7,7,7]
        // Output: 49
        int[] arr = new int[]{7, 7, 7, 7, 7, 7, 7};
        int expected = 49;

        int actual = solution.sumOfFlooredPairs(arr);

        assertEquals(expected, actual);
    }
}
