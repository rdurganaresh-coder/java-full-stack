package leetcode.arrays.lc_0442_find_all_duplicates_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0442_FindAllDuplicatesInAnArray}.
 * Problem: Find All Duplicates in an Array - https://leetcode.com/problems/find-all-duplicates-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0442_FindAllDuplicatesInAnArrayTest {

    private final Solution0442_FindAllDuplicatesInAnArray solution = new Solution0442_FindAllDuplicatesInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,2,7,8,2,3,1]
        // Output: [2,3]
        int[] nums = new int[]{4, 3, 2, 7, 8, 2, 3, 1};
        List<Integer> expected = List.of(2, 3);

        List<Integer> actual = solution.findDuplicates(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2]
        // Output: [1]
        int[] nums = new int[]{1, 1, 2};
        List<Integer> expected = List.of(1);

        List<Integer> actual = solution.findDuplicates(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1]
        // Output: []
        int[] nums = new int[]{1};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.findDuplicates(nums);

        assertEquals(expected, actual);
    }
}
