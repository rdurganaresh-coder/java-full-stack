package leetcode.dp.lc_2811_check_if_it_is_possible_to_split_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2811_CheckIfItIsPossibleToSplitArray}.
 * Problem: Check if it is Possible to Split Array - https://leetcode.com/problems/check-if-it-is-possible-to-split-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2811_CheckIfItIsPossibleToSplitArrayTest {

    private final Solution2811_CheckIfItIsPossibleToSplitArray solution = new Solution2811_CheckIfItIsPossibleToSplitArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2, 2, 1], m = 4
        // Output: true
        List<Integer> nums = new ArrayList<>(List.of(2, 2, 1));
        int m = 4;
        boolean expected = true;

        boolean actual = solution.canSplitArray(nums, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2, 1, 3], m = 5
        // Output: false
        List<Integer> nums = new ArrayList<>(List.of(2, 1, 3));
        int m = 5;
        boolean expected = false;

        boolean actual = solution.canSplitArray(nums, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2, 3, 3, 2, 3], m = 6
        // Output: true
        List<Integer> nums = new ArrayList<>(List.of(2, 3, 3, 2, 3));
        int m = 6;
        boolean expected = true;

        boolean actual = solution.canSplitArray(nums, m);

        assertEquals(expected, actual);
    }
}
