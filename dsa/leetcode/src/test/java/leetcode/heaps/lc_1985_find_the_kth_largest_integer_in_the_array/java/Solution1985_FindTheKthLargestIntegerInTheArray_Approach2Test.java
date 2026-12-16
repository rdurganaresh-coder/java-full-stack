package leetcode.heaps.lc_1985_find_the_kth_largest_integer_in_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1985_FindTheKthLargestIntegerInTheArray_Approach2}.
 * Problem: Find the Kth Largest Integer in the Array - https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1985_FindTheKthLargestIntegerInTheArray_Approach2Test {

    private final Solution1985_FindTheKthLargestIntegerInTheArray_Approach2 solution = new Solution1985_FindTheKthLargestIntegerInTheArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = ["3","6","7","10"], k = 4
        // Output: "3"
        String[] nums = new String[]{"3", "6", "7", "10"};
        int k = 4;
        String expected = "3";

        String actual = solution.kthLargestNumber(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = ["2","21","12","1"], k = 3
        // Output: "2"
        String[] nums = new String[]{"2", "21", "12", "1"};
        int k = 3;
        String expected = "2";

        String actual = solution.kthLargestNumber(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = ["0","0"], k = 2
        // Output: "0"
        String[] nums = new String[]{"0", "0"};
        int k = 2;
        String expected = "0";

        String actual = solution.kthLargestNumber(nums, k);

        assertEquals(expected, actual);
    }
}
