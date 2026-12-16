package leetcode.math_bits.lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3}.
 * Problem: Find Minimum Operations to Make All Elements Divisible by Three - https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3Test {

    private final Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3 solution = new Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 3
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 3;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,6,9]
        // Output: 0
        int[] nums = new int[]{3, 6, 9};
        int expected = 0;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }
}
