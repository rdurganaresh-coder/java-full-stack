package leetcode.math_bits.lc_3404_count_special_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3404_CountSpecialSubsequences_Approach1}.
 * Problem: Count Special Subsequences - https://leetcode.com/problems/count-special-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3404_CountSpecialSubsequences_Approach1Test {

    private final Solution3404_CountSpecialSubsequences_Approach1 solution = new Solution3404_CountSpecialSubsequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,3,6,1]
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 4, 3, 6, 1};
        long expected = 1L;

        long actual = solution.numberOfSubsequences(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,3,4,3,4,3,4]
        // Output: 3
        int[] nums = new int[]{3, 4, 3, 4, 3, 4, 3, 4};
        long expected = 3L;

        long actual = solution.numberOfSubsequences(nums);

        assertEquals(expected, actual);
    }
}
