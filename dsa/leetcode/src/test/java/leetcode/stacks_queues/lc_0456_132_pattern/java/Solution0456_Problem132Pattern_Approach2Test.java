package leetcode.stacks_queues.lc_0456_132_pattern.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0456_Problem132Pattern_Approach2}.
 * Problem: 132 Pattern - https://leetcode.com/problems/132-pattern/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0456_Problem132Pattern_Approach2Test {

    private final Solution0456_Problem132Pattern_Approach2 solution = new Solution0456_Problem132Pattern_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4};
        boolean expected = false;

        boolean actual = solution.find132pattern(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,4,2]
        // Output: true
        int[] nums = new int[]{3, 1, 4, 2};
        boolean expected = true;

        boolean actual = solution.find132pattern(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,3,2,0]
        // Output: true
        int[] nums = new int[]{-1, 3, 2, 0};
        boolean expected = true;

        boolean actual = solution.find132pattern(nums);

        assertEquals(expected, actual);
    }
}
