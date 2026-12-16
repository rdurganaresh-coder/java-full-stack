package leetcode.trees.lc_2932_maximum_strong_pair_xor_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2932_MaximumStrongPairXorI_Approach2}.
 * Problem: Maximum Strong Pair XOR I - https://leetcode.com/problems/maximum-strong-pair-xor-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2932_MaximumStrongPairXorI_Approach2Test {

    private final Solution2932_MaximumStrongPairXorI_Approach2 solution = new Solution2932_MaximumStrongPairXorI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 7
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int expected = 7;

        int actual = solution.maximumStrongPairXor(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,100]
        // Output: 0
        int[] nums = new int[]{10, 100};
        int expected = 0;

        int actual = solution.maximumStrongPairXor(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,6,25,30]
        // Output: 7
        int[] nums = new int[]{5, 6, 25, 30};
        int expected = 7;

        int actual = solution.maximumStrongPairXor(nums);

        assertEquals(expected, actual);
    }
}
