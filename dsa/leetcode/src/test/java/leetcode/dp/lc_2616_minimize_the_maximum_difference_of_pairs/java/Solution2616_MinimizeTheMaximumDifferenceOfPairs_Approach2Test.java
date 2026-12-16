package leetcode.dp.lc_2616_minimize_the_maximum_difference_of_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2}.
 * Problem: Minimize the Maximum Difference of Pairs - https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2Test {

    private final Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2 solution = new Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,1,2,7,1,3], p = 2
        // Output: 1
        int[] nums = new int[]{10, 1, 2, 7, 1, 3};
        int p = 2;
        int expected = 1;

        int actual = solution.minimizeMax(nums, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,2,1,2], p = 1
        // Output: 0
        int[] nums = new int[]{4, 2, 1, 2};
        int p = 1;
        int expected = 0;

        int actual = solution.minimizeMax(nums, p);

        assertEquals(expected, actual);
    }
}
