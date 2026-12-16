package leetcode.strings.lc_1946_largest_number_after_mutating_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1946_LargestNumberAfterMutatingSubstring_Approach2}.
 * Problem: Largest Number After Mutating Substring - https://leetcode.com/problems/largest-number-after-mutating-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1946_LargestNumberAfterMutatingSubstring_Approach2Test {

    private final Solution1946_LargestNumberAfterMutatingSubstring_Approach2 solution = new Solution1946_LargestNumberAfterMutatingSubstring_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "132", change = [9,8,5,0,3,6,4,2,6,8]
        // Output: "832"
        String nums = "132";
        int[] change = new int[]{9, 8, 5, 0, 3, 6, 4, 2, 6, 8};
        String expected = "832";

        String actual = solution.maximumNumber(nums, change);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "021", change = [9,4,3,5,7,2,1,9,0,6]
        // Output: "934"
        String nums = "021";
        int[] change = new int[]{9, 4, 3, 5, 7, 2, 1, 9, 0, 6};
        String expected = "934";

        String actual = solution.maximumNumber(nums, change);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "5", change = [1,4,7,5,3,2,5,6,9,4]
        // Output: "5"
        String nums = "5";
        int[] change = new int[]{1, 4, 7, 5, 3, 2, 5, 6, 9, 4};
        String expected = "5";

        String actual = solution.maximumNumber(nums, change);

        assertEquals(expected, actual);
    }
}
