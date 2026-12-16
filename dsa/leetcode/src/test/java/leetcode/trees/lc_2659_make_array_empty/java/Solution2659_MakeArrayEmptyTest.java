package leetcode.trees.lc_2659_make_array_empty.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2659_MakeArrayEmpty}.
 * Problem: Make Array Empty - https://leetcode.com/problems/make-array-empty/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2659_MakeArrayEmptyTest {

    private final Solution2659_MakeArrayEmpty solution = new Solution2659_MakeArrayEmpty();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,-1]
        // Output: 5
        int[] nums = new int[]{3, 4, -1};
        long expected = 5L;

        long actual = solution.countOperationsToEmptyArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,4,3]
        // Output: 5
        int[] nums = new int[]{1, 2, 4, 3};
        long expected = 5L;

        long actual = solution.countOperationsToEmptyArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 3
        int[] nums = new int[]{1, 2, 3};
        long expected = 3L;

        long actual = solution.countOperationsToEmptyArray(nums);

        assertEquals(expected, actual);
    }
}
