package leetcode.two_pointers.lc_2592_maximize_greatness_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2592_MaximizeGreatnessOfAnArray}.
 * Problem: Maximize Greatness of an Array - https://leetcode.com/problems/maximize-greatness-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2592_MaximizeGreatnessOfAnArrayTest {

    private final Solution2592_MaximizeGreatnessOfAnArray solution = new Solution2592_MaximizeGreatnessOfAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,2,1,3,1]
        // Output: 4
        int[] nums = new int[]{1, 3, 5, 2, 1, 3, 1};
        int expected = 4;

        int actual = solution.maximizeGreatness(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 3
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 3;

        int actual = solution.maximizeGreatness(nums);

        assertEquals(expected, actual);
    }
}
