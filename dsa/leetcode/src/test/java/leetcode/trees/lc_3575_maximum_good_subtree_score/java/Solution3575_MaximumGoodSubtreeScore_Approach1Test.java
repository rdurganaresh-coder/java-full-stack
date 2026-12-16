package leetcode.trees.lc_3575_maximum_good_subtree_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3575_MaximumGoodSubtreeScore_Approach1}.
 * Problem: Maximum Good Subtree Score - https://leetcode.com/problems/maximum-good-subtree-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3575_MaximumGoodSubtreeScore_Approach1Test {

    private final Solution3575_MaximumGoodSubtreeScore_Approach1 solution = new Solution3575_MaximumGoodSubtreeScore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  vals = [2,3], par = [-1,0]
        // Output: 8
        int[] vals = new int[]{2, 3};
        int[] par = new int[]{-1, 0};
        int expected = 8;

        int actual = solution.goodSubtreeSum(vals, par);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  vals = [1,5,2], par = [-1,0,0]
        // Output: 15
        int[] vals = new int[]{1, 5, 2};
        int[] par = new int[]{-1, 0, 0};
        int expected = 15;

        int actual = solution.goodSubtreeSum(vals, par);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  vals = [34,1,2], par = [-1,0,1]
        // Output: 42
        int[] vals = new int[]{34, 1, 2};
        int[] par = new int[]{-1, 0, 1};
        int expected = 42;

        int actual = solution.goodSubtreeSum(vals, par);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  vals = [3,22,5], par = [-1,0,1]
        // Output: 18
        int[] vals = new int[]{3, 22, 5};
        int[] par = new int[]{-1, 0, 1};
        int expected = 18;

        int actual = solution.goodSubtreeSum(vals, par);

        assertEquals(expected, actual);
    }
}
