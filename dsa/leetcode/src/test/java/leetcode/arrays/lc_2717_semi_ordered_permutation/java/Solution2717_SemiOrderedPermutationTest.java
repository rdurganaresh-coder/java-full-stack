package leetcode.arrays.lc_2717_semi_ordered_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2717_SemiOrderedPermutation}.
 * Problem: Semi-Ordered Permutation - https://leetcode.com/problems/semi-ordered-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2717_SemiOrderedPermutationTest {

    private final Solution2717_SemiOrderedPermutation solution = new Solution2717_SemiOrderedPermutation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,4,3]
        // Output: 2
        int[] nums = new int[]{2, 1, 4, 3};
        int expected = 2;

        int actual = solution.semiOrderedPermutation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,1,3]
        // Output: 3
        int[] nums = new int[]{2, 4, 1, 3};
        int expected = 3;

        int actual = solution.semiOrderedPermutation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,4,2,5]
        // Output: 0
        int[] nums = new int[]{1, 3, 4, 2, 5};
        int expected = 0;

        int actual = solution.semiOrderedPermutation(nums);

        assertEquals(expected, actual);
    }
}
