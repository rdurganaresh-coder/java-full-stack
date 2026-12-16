package leetcode.arrays.lc_1375_number_of_times_binary_string_is_prefix_aligned.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1375_NumberOfTimesBinaryStringIsPrefixAligned}.
 * Problem: Number of Times Binary String Is Prefix-Aligned - https://leetcode.com/problems/number-of-times-binary-string-is-prefix-aligned/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1375_NumberOfTimesBinaryStringIsPrefixAlignedTest {

    private final Solution1375_NumberOfTimesBinaryStringIsPrefixAligned solution = new Solution1375_NumberOfTimesBinaryStringIsPrefixAligned();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  flips = [3,2,4,1,5]
        // Output: 2
        int[] flips = new int[]{3, 2, 4, 1, 5};
        int expected = 2;

        int actual = solution.numTimesAllBlue(flips);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  flips = [4,1,2,3]
        // Output: 1
        int[] flips = new int[]{4, 1, 2, 3};
        int expected = 1;

        int actual = solution.numTimesAllBlue(flips);

        assertEquals(expected, actual);
    }
}
