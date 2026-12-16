package leetcode.trees.lc_0493_reverse_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0493_ReversePairs_Approach2}.
 * Problem: Reverse Pairs - https://leetcode.com/problems/reverse-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0493_ReversePairs_Approach2Test {

    private final Solution0493_ReversePairs_Approach2 solution = new Solution0493_ReversePairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,3,1]
        // Output: 2
        int[] nums = new int[]{1, 3, 2, 3, 1};
        int expected = 2;

        int actual = solution.reversePairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,3,5,1]
        // Output: 3
        int[] nums = new int[]{2, 4, 3, 5, 1};
        int expected = 3;

        int actual = solution.reversePairs(nums);

        assertEquals(expected, actual);
    }
}
