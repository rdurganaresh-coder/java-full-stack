package leetcode.dp.lc_2767_partition_string_into_minimum_beautiful_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2767_PartitionStringIntoMinimumBeautifulSubstrings}.
 * Problem: Partition String Into Minimum Beautiful Substrings - https://leetcode.com/problems/partition-string-into-minimum-beautiful-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2767_PartitionStringIntoMinimumBeautifulSubstringsTest {

    private final Solution2767_PartitionStringIntoMinimumBeautifulSubstrings solution = new Solution2767_PartitionStringIntoMinimumBeautifulSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1011"
        // Output: 2
        String s = "1011";
        int expected = 2;

        int actual = solution.minimumBeautifulSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "111"
        // Output: 3
        String s = "111";
        int expected = 3;

        int actual = solution.minimumBeautifulSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0"
        // Output: -1
        String s = "0";
        int expected = -1;

        int actual = solution.minimumBeautifulSubstrings(s);

        assertEquals(expected, actual);
    }
}
