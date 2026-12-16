package leetcode.trees.lc_1649_create_sorted_array_through_instructions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1649_CreateSortedArrayThroughInstructions}.
 * Problem: Create Sorted Array through Instructions - https://leetcode.com/problems/create-sorted-array-through-instructions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1649_CreateSortedArrayThroughInstructionsTest {

    private final Solution1649_CreateSortedArrayThroughInstructions solution = new Solution1649_CreateSortedArrayThroughInstructions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  instructions = [1,5,6,2]
        // Output: 1
        int[] instructions = new int[]{1, 5, 6, 2};
        int expected = 1;

        int actual = solution.createSortedArray(instructions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  instructions = [1,2,3,6,5,4]
        // Output: 3
        int[] instructions = new int[]{1, 2, 3, 6, 5, 4};
        int expected = 3;

        int actual = solution.createSortedArray(instructions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  instructions = [1,3,3,3,2,4,2,1,2]
        // Output: 4
        int[] instructions = new int[]{1, 3, 3, 3, 2, 4, 2, 1, 2};
        int expected = 4;

        int actual = solution.createSortedArray(instructions);

        assertEquals(expected, actual);
    }
}
