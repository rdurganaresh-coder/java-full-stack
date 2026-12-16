package leetcode.arrays.lc_1291_sequential_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1291_SequentialDigits_Approach2}.
 * Problem: Sequential Digits - https://leetcode.com/problems/sequential-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1291_SequentialDigits_Approach2Test {

    private final Solution1291_SequentialDigits_Approach2 solution = new Solution1291_SequentialDigits_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  low = 100, high = 300
        // Output: [123,234]
        int low = 100;
        int high = 300;
        List<Integer> expected = List.of(123, 234);

        List<Integer> actual = solution.sequentialDigits(low, high);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  low = 1000, high = 13000
        // Output: [1234,2345,3456,4567,5678,6789,12345]
        int low = 1000;
        int high = 13000;
        List<Integer> expected = List.of(1234, 2345, 3456, 4567, 5678, 6789, 12345);

        List<Integer> actual = solution.sequentialDigits(low, high);

        assertEquals(expected, actual);
    }
}
