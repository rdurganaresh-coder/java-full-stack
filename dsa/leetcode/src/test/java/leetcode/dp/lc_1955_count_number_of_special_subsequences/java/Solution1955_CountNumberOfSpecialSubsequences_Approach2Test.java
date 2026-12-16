package leetcode.dp.lc_1955_count_number_of_special_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1955_CountNumberOfSpecialSubsequences_Approach2}.
 * Problem: Count Number of Special Subsequences - https://leetcode.com/problems/count-number-of-special-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1955_CountNumberOfSpecialSubsequences_Approach2Test {

    private final Solution1955_CountNumberOfSpecialSubsequences_Approach2 solution = new Solution1955_CountNumberOfSpecialSubsequences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,2,2]
        // Output: 3
        int[] nums = new int[]{0, 1, 2, 2};
        int expected = 3;

        int actual = solution.countSpecialSubsequences(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,0,0]
        // Output: 0
        int[] nums = new int[]{2, 2, 0, 0};
        int expected = 0;

        int actual = solution.countSpecialSubsequences(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,1,2,0,1,2]
        // Output: 7
        int[] nums = new int[]{0, 1, 2, 0, 1, 2};
        int expected = 7;

        int actual = solution.countSpecialSubsequences(nums);

        assertEquals(expected, actual);
    }
}
