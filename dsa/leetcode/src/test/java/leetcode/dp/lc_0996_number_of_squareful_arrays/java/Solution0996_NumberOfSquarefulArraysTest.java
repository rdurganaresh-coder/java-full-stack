package leetcode.dp.lc_0996_number_of_squareful_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0996_NumberOfSquarefulArrays}.
 * Problem: Number of Squareful Arrays - https://leetcode.com/problems/number-of-squareful-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0996_NumberOfSquarefulArraysTest {

    private final Solution0996_NumberOfSquarefulArrays solution = new Solution0996_NumberOfSquarefulArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,17,8]
        // Output: 2
        int[] nums = new int[]{1, 17, 8};
        int expected = 2;

        int actual = solution.numSquarefulPerms(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2]
        // Output: 1
        int[] nums = new int[]{2, 2, 2};
        int expected = 1;

        int actual = solution.numSquarefulPerms(nums);

        assertEquals(expected, actual);
    }
}
