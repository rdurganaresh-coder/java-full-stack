package leetcode.dp.lc_1449_form_largest_integer_with_digits_that_add_up_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1}.
 * Problem: Form Largest Integer With Digits That Add up to Target - https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1Test {

    private final Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1 solution = new Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cost = [4,3,2,5,6,7,2,5,5], target = 9
        // Output: "7772"
        int[] cost = new int[]{4, 3, 2, 5, 6, 7, 2, 5, 5};
        int target = 9;
        String expected = "7772";

        String actual = solution.largestNumber(cost, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cost = [7,6,5,5,5,6,8,7,8], target = 12
        // Output: "85"
        int[] cost = new int[]{7, 6, 5, 5, 5, 6, 8, 7, 8};
        int target = 12;
        String expected = "85";

        String actual = solution.largestNumber(cost, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  cost = [2,4,6,2,4,6,4,4,4], target = 5
        // Output: "0"
        int[] cost = new int[]{2, 4, 6, 2, 4, 6, 4, 4, 4};
        int target = 5;
        String expected = "0";

        String actual = solution.largestNumber(cost, target);

        assertEquals(expected, actual);
    }
}
