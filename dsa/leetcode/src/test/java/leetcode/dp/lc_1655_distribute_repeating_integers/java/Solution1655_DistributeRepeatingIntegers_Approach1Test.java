package leetcode.dp.lc_1655_distribute_repeating_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1655_DistributeRepeatingIntegers_Approach1}.
 * Problem: Distribute Repeating Integers - https://leetcode.com/problems/distribute-repeating-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1655_DistributeRepeatingIntegers_Approach1Test {

    private final Solution1655_DistributeRepeatingIntegers_Approach1 solution = new Solution1655_DistributeRepeatingIntegers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4], quantity = [2]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4};
        int[] quantity = new int[]{2};
        boolean expected = false;

        boolean actual = solution.canDistribute(nums, quantity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,3], quantity = [2]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 3};
        int[] quantity = new int[]{2};
        boolean expected = true;

        boolean actual = solution.canDistribute(nums, quantity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2,2], quantity = [2,2]
        // Output: true
        int[] nums = new int[]{1, 1, 2, 2};
        int[] quantity = new int[]{2, 2};
        boolean expected = true;

        boolean actual = solution.canDistribute(nums, quantity);

        assertEquals(expected, actual);
    }
}
