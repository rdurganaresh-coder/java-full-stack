package leetcode.arrays.lc_2574_left_and_right_sum_differences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2574_LeftAndRightSumDifferences_Approach3}.
 * Problem: Left and Right Sum Differences - https://leetcode.com/problems/left-and-right-sum-differences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2574_LeftAndRightSumDifferences_Approach3Test {

    private final Solution2574_LeftAndRightSumDifferences_Approach3 solution = new Solution2574_LeftAndRightSumDifferences_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,4,8,3]
        // Output: [15,1,11,22]
        int[] nums = new int[]{10, 4, 8, 3};
        int[] expected = new int[]{15, 1, 11, 22};

        int[] actual = solution.leftRightDifference(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1]
        // Output: [0]
        int[] nums = new int[]{1};
        int[] expected = new int[]{0};

        int[] actual = solution.leftRightDifference(nums);

        assertArrayEquals(expected, actual);
    }
}
