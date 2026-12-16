package leetcode.arrays.lc_2766_relocate_marbles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2766_RelocateMarbles}.
 * Problem: Relocate Marbles - https://leetcode.com/problems/relocate-marbles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2766_RelocateMarblesTest {

    private final Solution2766_RelocateMarbles solution = new Solution2766_RelocateMarbles();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,6,7,8], moveFrom = [1,7,2], moveTo = [2,9,5]
        // Output: [5,6,8,9]
        int[] nums = new int[]{1, 6, 7, 8};
        int[] moveFrom = new int[]{1, 7, 2};
        int[] moveTo = new int[]{2, 9, 5};
        List<Integer> expected = List.of(5, 6, 8, 9);

        List<Integer> actual = solution.relocateMarbles(nums, moveFrom, moveTo);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,3,3], moveFrom = [1,3], moveTo = [2,2]
        // Output: [2]
        int[] nums = new int[]{1, 1, 3, 3};
        int[] moveFrom = new int[]{1, 3};
        int[] moveTo = new int[]{2, 2};
        List<Integer> expected = List.of(2);

        List<Integer> actual = solution.relocateMarbles(nums, moveFrom, moveTo);

        assertEquals(expected, actual);
    }
}
