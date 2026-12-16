package leetcode.two_pointers.lc_0015_3sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0015_Problem3sum_Approach1}.
 * Problem: 3Sum - https://leetcode.com/problems/3sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0015_Problem3sum_Approach1Test {

    private final Solution0015_Problem3sum_Approach1 solution = new Solution0015_Problem3sum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,0,1,2,-1,-4]
        // Output: [[-1,-1,2],[-1,0,1]]
        int[] nums = new int[]{-1, 0, 1, 2, -1, -4};
        List<List<Integer>> expected = List.of(List.of(-1, -1, 2), List.of(-1, 0, 1));

        List<List<Integer>> actual = solution.threeSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,1]
        // Output: []
        int[] nums = new int[]{0, 1, 1};
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.threeSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,0,0]
        // Output: [[0,0,0]]
        int[] nums = new int[]{0, 0, 0};
        List<List<Integer>> expected = List.of(List.of(0, 0, 0));

        List<List<Integer>> actual = solution.threeSum(nums);

        assertEquals(expected, actual);
    }
}
