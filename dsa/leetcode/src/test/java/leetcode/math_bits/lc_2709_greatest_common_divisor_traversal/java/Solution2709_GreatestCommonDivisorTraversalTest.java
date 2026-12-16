package leetcode.math_bits.lc_2709_greatest_common_divisor_traversal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2709_GreatestCommonDivisorTraversal}.
 * Problem: Greatest Common Divisor Traversal - https://leetcode.com/problems/greatest-common-divisor-traversal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2709_GreatestCommonDivisorTraversalTest {

    private final Solution2709_GreatestCommonDivisorTraversal solution = new Solution2709_GreatestCommonDivisorTraversal();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,6]
        // Output: true
        int[] nums = new int[]{2, 3, 6};
        boolean expected = true;

        boolean actual = solution.canTraverseAllPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,9,5]
        // Output: false
        int[] nums = new int[]{3, 9, 5};
        boolean expected = false;

        boolean actual = solution.canTraverseAllPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,3,12,8]
        // Output: true
        int[] nums = new int[]{4, 3, 12, 8};
        boolean expected = true;

        boolean actual = solution.canTraverseAllPairs(nums);

        assertEquals(expected, actual);
    }
}
