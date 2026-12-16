package leetcode.math_bits.lc_1819_number_of_different_subsequences_gcds.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1819_NumberOfDifferentSubsequencesGcds_Approach2}.
 * Problem: Number of Different Subsequences GCDs - https://leetcode.com/problems/number-of-different-subsequences-gcds/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1819_NumberOfDifferentSubsequencesGcds_Approach2Test {

    private final Solution1819_NumberOfDifferentSubsequencesGcds_Approach2 solution = new Solution1819_NumberOfDifferentSubsequencesGcds_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,10,3]
        // Output: 5
        int[] nums = new int[]{6, 10, 3};
        int expected = 5;

        int actual = solution.countDifferentSubsequenceGCDs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,15,40,5,6]
        // Output: 7
        int[] nums = new int[]{5, 15, 40, 5, 6};
        int expected = 7;

        int actual = solution.countDifferentSubsequenceGCDs(nums);

        assertEquals(expected, actual);
    }
}
