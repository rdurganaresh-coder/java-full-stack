package leetcode.stacks_queues.lc_2216_minimum_deletions_to_make_array_beautiful.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2216_MinimumDeletionsToMakeArrayBeautiful}.
 * Problem: Minimum Deletions to Make Array Beautiful - https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2216_MinimumDeletionsToMakeArrayBeautifulTest {

    private final Solution2216_MinimumDeletionsToMakeArrayBeautiful solution = new Solution2216_MinimumDeletionsToMakeArrayBeautiful();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,3,5]
        // Output: 1
        int[] nums = new int[]{1, 1, 2, 3, 5};
        int expected = 1;

        int actual = solution.minDeletion(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,2,3,3]
        // Output: 2
        int[] nums = new int[]{1, 1, 2, 2, 3, 3};
        int expected = 2;

        int actual = solution.minDeletion(nums);

        assertEquals(expected, actual);
    }
}
