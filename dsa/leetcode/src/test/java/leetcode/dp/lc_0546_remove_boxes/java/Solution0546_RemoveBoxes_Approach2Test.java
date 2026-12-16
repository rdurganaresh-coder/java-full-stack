package leetcode.dp.lc_0546_remove_boxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0546_RemoveBoxes_Approach2}.
 * Problem: Remove Boxes - https://leetcode.com/problems/remove-boxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0546_RemoveBoxes_Approach2Test {

    private final Solution0546_RemoveBoxes_Approach2 solution = new Solution0546_RemoveBoxes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  boxes = [1,3,2,2,2,3,4,3,1]
        // Output: 23
        int[] boxes = new int[]{1, 3, 2, 2, 2, 3, 4, 3, 1};
        int expected = 23;

        int actual = solution.removeBoxes(boxes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  boxes = [1,1,1]
        // Output: 9
        int[] boxes = new int[]{1, 1, 1};
        int expected = 9;

        int actual = solution.removeBoxes(boxes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  boxes = [1]
        // Output: 1
        int[] boxes = new int[]{1};
        int expected = 1;

        int actual = solution.removeBoxes(boxes);

        assertEquals(expected, actual);
    }
}
