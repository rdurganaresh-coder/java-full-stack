package leetcode.strings.lc_2023_number_of_pairs_of_strings_with_concatenation_equal_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget}.
 * Problem: Number of Pairs of Strings With Concatenation Equal to Target - https://leetcode.com/problems/number-of-pairs-of-strings-with-concatenation-equal-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTargetTest {

    private final Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget solution = new Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = ["777","7","77","77"], target = "7777"
        // Output: 4
        String[] nums = new String[]{"777", "7", "77", "77"};
        String target = "7777";
        int expected = 4;

        int actual = solution.numOfPairs(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = ["123","4","12","34"], target = "1234"
        // Output: 2
        String[] nums = new String[]{"123", "4", "12", "34"};
        String target = "1234";
        int expected = 2;

        int actual = solution.numOfPairs(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = ["1","1","1"], target = "11"
        // Output: 6
        String[] nums = new String[]{"1", "1", "1"};
        String target = "11";
        int expected = 6;

        int actual = solution.numOfPairs(nums, target);

        assertEquals(expected, actual);
    }
}
