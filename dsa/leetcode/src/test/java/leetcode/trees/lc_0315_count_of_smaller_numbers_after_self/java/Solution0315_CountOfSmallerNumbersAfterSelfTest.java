package leetcode.trees.lc_0315_count_of_smaller_numbers_after_self.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0315_CountOfSmallerNumbersAfterSelf}.
 * Problem: Count of Smaller Numbers After Self - https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0315_CountOfSmallerNumbersAfterSelfTest {

    private final Solution0315_CountOfSmallerNumbersAfterSelf solution = new Solution0315_CountOfSmallerNumbersAfterSelf();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,2,6,1]
        // Output: [2,1,1,0]
        int[] nums = new int[]{5, 2, 6, 1};
        List<Integer> expected = List.of(2, 1, 1, 0);

        List<Integer> actual = solution.countSmaller(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1]
        // Output: [0]
        int[] nums = new int[]{-1};
        List<Integer> expected = List.of(0);

        List<Integer> actual = solution.countSmaller(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,-1]
        // Output: [0,0]
        int[] nums = new int[]{-1, -1};
        List<Integer> expected = List.of(0, 0);

        List<Integer> actual = solution.countSmaller(nums);

        assertEquals(expected, actual);
    }
}
