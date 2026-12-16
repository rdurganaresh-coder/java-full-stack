package leetcode.two_pointers.lc_0457_circular_array_loop.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0457_CircularArrayLoop}.
 * Problem: Circular Array Loop - https://leetcode.com/problems/circular-array-loop/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0457_CircularArrayLoopTest {

    private final Solution0457_CircularArrayLoop solution = new Solution0457_CircularArrayLoop();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,-1,1,2,2]
        // Output: true
        int[] nums = new int[]{2, -1, 1, 2, 2};
        boolean expected = true;

        boolean actual = solution.circularArrayLoop(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-2,-3,-4,-5,6]
        // Output: false
        int[] nums = new int[]{-1, -2, -3, -4, -5, 6};
        boolean expected = false;

        boolean actual = solution.circularArrayLoop(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,-1,5,1,4]
        // Output: true
        int[] nums = new int[]{1, -1, 5, 1, 4};
        boolean expected = true;

        boolean actual = solution.circularArrayLoop(nums);

        assertEquals(expected, actual);
    }
}
