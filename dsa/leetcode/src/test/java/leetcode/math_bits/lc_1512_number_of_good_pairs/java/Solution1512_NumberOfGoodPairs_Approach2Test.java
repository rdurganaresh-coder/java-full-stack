package leetcode.math_bits.lc_1512_number_of_good_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1512_NumberOfGoodPairs_Approach2}.
 * Problem: Number of Good Pairs - https://leetcode.com/problems/number-of-good-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1512_NumberOfGoodPairs_Approach2Test {

    private final Solution1512_NumberOfGoodPairs_Approach2 solution = new Solution1512_NumberOfGoodPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1,1,3]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 1, 1, 3};
        int expected = 4;

        int actual = solution.numIdenticalPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1]
        // Output: 6
        int[] nums = new int[]{1, 1, 1, 1};
        int expected = 6;

        int actual = solution.numIdenticalPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int expected = 0;

        int actual = solution.numIdenticalPairs(nums);

        assertEquals(expected, actual);
    }
}
