package leetcode.arrays.lc_2453_destroy_sequential_targets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2453_DestroySequentialTargets}.
 * Problem: Destroy Sequential Targets - https://leetcode.com/problems/destroy-sequential-targets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2453_DestroySequentialTargetsTest {

    private final Solution2453_DestroySequentialTargets solution = new Solution2453_DestroySequentialTargets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,7,8,1,1,5], space = 2
        // Output: 1
        int[] nums = new int[]{3, 7, 8, 1, 1, 5};
        int space = 2;
        int expected = 1;

        int actual = solution.destroyTargets(nums, space);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,5,2,4,6], space = 2
        // Output: 1
        int[] nums = new int[]{1, 3, 5, 2, 4, 6};
        int space = 2;
        int expected = 1;

        int actual = solution.destroyTargets(nums, space);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [6,2,5], space = 100
        // Output: 2
        int[] nums = new int[]{6, 2, 5};
        int space = 100;
        int expected = 2;

        int actual = solution.destroyTargets(nums, space);

        assertEquals(expected, actual);
    }
}
