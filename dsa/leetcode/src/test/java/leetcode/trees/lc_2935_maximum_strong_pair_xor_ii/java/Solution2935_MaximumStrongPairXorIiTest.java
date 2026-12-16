package leetcode.trees.lc_2935_maximum_strong_pair_xor_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2935_MaximumStrongPairXorIi}.
 * Problem: Maximum Strong Pair XOR II - https://leetcode.com/problems/maximum-strong-pair-xor-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2935_MaximumStrongPairXorIiTest {

    private final Solution2935_MaximumStrongPairXorIi solution = new Solution2935_MaximumStrongPairXorIi();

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
        // Input:  nums = [500,520,2500,3000]
        // Output: 1020
        int[] nums = new int[]{500, 520, 2500, 3000};
        int expected = 1020;

        int actual = solution.maximumStrongPairXor(nums);

        assertEquals(expected, actual);
    }
}
