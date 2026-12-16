package leetcode.arrays.lc_0448_find_all_numbers_disappeared_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0448_FindAllNumbersDisappearedInAnArray_Approach1}.
 * Problem: Find All Numbers Disappeared in an Array - https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0448_FindAllNumbersDisappearedInAnArray_Approach1Test {

    private final Solution0448_FindAllNumbersDisappearedInAnArray_Approach1 solution = new Solution0448_FindAllNumbersDisappearedInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,2,7,8,2,3,1]
        // Output: [5,6]
        int[] nums = new int[]{4, 3, 2, 7, 8, 2, 3, 1};
        List<Integer> expected = List.of(5, 6);

        List<Integer> actual = solution.findDisappearedNumbers(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1]
        // Output: [2]
        int[] nums = new int[]{1, 1};
        List<Integer> expected = List.of(2);

        List<Integer> actual = solution.findDisappearedNumbers(nums);

        assertEquals(expected, actual);
    }
}
